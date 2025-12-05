package com.fsc.integration.smart.service.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsc.integration.smart.service.dtos.mapper.TransactionMapper;
import com.fsc.integration.smart.service.dtos.transaction.AuthRequest;
import com.fsc.integration.smart.service.dtos.transaction.AuthResponse;
import com.fsc.integration.smart.service.dtos.transaction.Context;
import com.fsc.integration.smart.service.dtos.transaction.SmartTransactionRequest;
import com.fsc.integration.smart.service.dtos.transaction.MifirTransaction;
import com.fsc.integration.smart.service.dtos.transaction.TransactionDto;
import com.fsc.integration.smart.service.dtos.transaction.TransactionRequest;
import com.fsc.integration.smart.service.dtos.transaction.TransactionResponse;
import com.fsc.integration.smart.service.transaction.Transaction;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class SmartIntegrationServiceImpl implements SmartIntegrationService {

    private static final Logger log = LoggerFactory.getLogger(SmartIntegrationServiceImpl.class);

    private static final String SUBMIT_KFN_DEALS_URN = "/submitkfndeals";
    private static final String GET_TOKEN_URN = "/gettoken";
    private static final String BEARER = "Bearer";
    private static final String TOKEN = "token.";
    private static final String DATE_FORMAT = "yyyyMMdd";
    private static final String HMAC_SHA_256 = "HmacSHA256";

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private ObjectMapper objectMapper;

    @Value("${minfin.smart.url}")
    private String smartUrl;
    @Value("${minfin.smart.api.key}")
    private String apiKey;
    @Value("${minfin.smart.api.secret}")
    private String apiSecret;

    @Autowired
    private TransactionMapper transactionMapper;

    @Retryable(retryFor = {ResourceAccessException.class},
            backoff = @Backoff(delay = 60000, multiplier = 3, maxDelay = 300000), maxAttempts = 3, recover = "recover",
            noRetryFor = {HttpClientErrorException.class, HttpServerErrorException.class})
    @Override
    public ResponseEntity<TransactionResponse> sendTransactions(List<Transaction> transactions) {
        log.info("SMART :: sent transaction to SMART");
        ResponseEntity<AuthResponse> auth = authenticate();
        List<MifirTransaction> mifirTransactions = createTransactionBuyerList(transactions);
        if (auth.getBody().isAuthenticated()) {
            URI uri = null;
            try {
                uri = new URI(smartUrl + SUBMIT_KFN_DEALS_URN);
            } catch (URISyntaxException e) {
                log.error("Error while creating SMART API URI. {}", e.getMessage());
            }

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.AUTHORIZATION, BEARER + StringUtils.SPACE + auth.getBody().getToken());

            List<TransactionDto> transactionDtos = transactionMapper.transactionsToTransactionDtoList(transactions);

            SmartTransactionRequest transactionsRequest = prepareTransactionRequest(transactionDtos);

            try {
                log.info("SMART :: Sending MIFIR transactions to SMART with id`s: {}",
                        mifirTransactions.stream().map(MifirTransaction::getTransactionId).toList());

                TransactionResponse responseBody = restTemplate.exchange(
                        uri, HttpMethod.POST, new HttpEntity<>(transactionsRequest, headers), TransactionResponse.class).getBody();
                responseBody.setMifirTransactions(mifirTransactions);

                log.info("SMART :: Succesfully send MIFIR transactions to SMART with id`s: {}",
                        mifirTransactions.stream().map(MifirTransaction::getTransactionId).toList());
                return ResponseEntity.ok().body(responseBody);
            } catch (HttpClientErrorException | HttpServerErrorException ex) {
                log.error("SMART :: Error sending MIFIR transactions to SMART with id`s: {}",
                        mifirTransactions.stream().map(MifirTransaction::getTransactionId).toList());
                TransactionResponse err = getTransactionResponse(ex, mifirTransactions);
                return ResponseEntity.status(ex.getStatusCode()).body(err);
            }

        } else {
            TransactionResponse transactionResponse = new TransactionResponse();

            transactionResponse.setResult(auth.getBody().isAuthenticated());
            transactionResponse.setMessage(auth.getBody().getMessage());
            transactionResponse.setMifirTransactions(mifirTransactions);

            return ResponseEntity.status(auth.getStatusCode()).body(transactionResponse);
        }
    }

    private TransactionResponse getTransactionResponse(HttpStatusCodeException ex, List<MifirTransaction> mifirTransactions) {
        TransactionResponse err = new TransactionResponse();
        try {
            err = ex.getResponseBodyAs(TransactionResponse.class);
        } catch (Exception exception) {
            log.error("SMART :: Error sending MIFIR transactions to SMART with id`s: {}, {}",
                    mifirTransactions.stream().map(MifirTransaction::getTransactionId).toList(), ex, exception);
            err.setResult(false);
            err.setMessage(ex.getMessage());
        }
        err.setMifirTransactions(mifirTransactions);
        return err;
    }

    @Recover
    public ResponseEntity<TransactionResponse> recover(ResourceAccessException ex, TransactionRequest request) {
        log.error("ResourceAccessException thrown at 3rd attempt.",  ex);

        TransactionResponse transactionResponse = new TransactionResponse();

        transactionResponse.setResult(false);
        transactionResponse.setMessage(ex.getMessage());
        transactionResponse.setMifirTransactions(createTransactionBuyerList(request.getTransactions()));

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(transactionResponse);
    }

    private Context getContext() {
        Context context = new Context();

        LocalDate currDate = LocalDate.now();
        context.setReportYear(currDate.getYear());
        context.setReportMonth(currDate.getMonthValue() - 1);
        return context;
    }

    private ResponseEntity<AuthResponse> authenticate() {

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.add(HttpHeaders.AUTHORIZATION, BEARER + StringUtils.SPACE + TOKEN + apiKey);
        httpHeaders.add(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);

        LocalDate date = LocalDateTime.now().toLocalDate();
        String data = date.format(DateTimeFormatter.ofPattern(DATE_FORMAT));

        SecretKeySpec secretKeySpec = new SecretKeySpec(apiSecret.getBytes(), HMAC_SHA_256);
        Mac mac = null;
        try {
            mac = Mac.getInstance(HMAC_SHA_256);
            mac.init(secretKeySpec);
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            log.error("Error while creating HAMC256 key. {}", e.getMessage());
        }

        String hex = bytesToHex(mac.doFinal(data.getBytes()));

        AuthRequest auth = new AuthRequest(data,hex);

        byte[] arr = new byte[0];
        try {
            arr = objectMapper.writeValueAsBytes(auth);
        } catch (JsonProcessingException e) {
            log.error("Error while calculating Content-Length request header. {}", e.getMessage());
        }

        HttpEntity<AuthRequest> entity = new HttpEntity<>(auth, httpHeaders);

        httpHeaders.setContentLength(arr.length);

        ResponseEntity<AuthResponse> response;
        try {
            response = restTemplate.exchange(smartUrl + GET_TOKEN_URN, HttpMethod.GET, entity, AuthResponse.class);
            log.info("SMART :: Successfully authenticated against MinFin SMART service");
        } catch (HttpClientErrorException | HttpServerErrorException ex) {
            response = ResponseEntity.status(ex.getStatusCode()).body(ex.getResponseBodyAs(AuthResponse.class));
            log.error("SMART :: Error while  authenticating against MinFin SMART service");
        }
        return response;
    }

    private String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    private SmartTransactionRequest prepareTransactionRequest(List<TransactionDto> transactionDtos) {
        SmartTransactionRequest transactionsRequest = new SmartTransactionRequest();
        transactionsRequest.setContext(getContext());
        transactionsRequest.setTransactions(transactionDtos);
        return transactionsRequest;
    }

    private List<MifirTransaction> createTransactionBuyerList(List<Transaction> transactions) {
        List<MifirTransaction> mifirTransactions = new ArrayList<>();
        transactions.forEach(transaction -> {
            mifirTransactions.add(
                    new MifirTransaction(
                            transaction.getTransactionId(),
                            transaction.getInstrumentId(),
                            transaction.getBuyerAgentLei(),
                            transaction.getSellerLei()));
        });

        return mifirTransactions;
    }
}
