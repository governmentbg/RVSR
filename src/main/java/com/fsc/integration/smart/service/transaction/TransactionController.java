package com.fsc.integration.smart.service.transaction;

import com.fsc.integration.smart.service.dtos.DataResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
@SecurityRequirement(name = "Basic Authentication")
public class TransactionController {

    private static final Logger LOGGER = LoggerFactory.getLogger(TransactionController.class);

    private static final String BASIC_AUTH_REQUIRED = "Basic authentication required!";

    private final ProcessSmartTransactionsJob processSmartTransactionsJob;

    public TransactionController(ProcessSmartTransactionsJob processSmartTransactionsJob) {
        this.processSmartTransactionsJob = processSmartTransactionsJob;
    }

    @Operation(description = "${transaction.operation.description}", summary = "${transaction.operation.summary}",
            responses = {
                @ApiResponse(responseCode = "200", description = "Standard response for successful HTTP request."),
                @ApiResponse(responseCode = "401", description = "UNAUTHORIZED - Authorization information is missing or invalid"),
                @ApiResponse(responseCode = "403", description = "FORBIDDEN - User has no rights to access this resource")
            })
    @PostMapping("transaction-manual")
    public ResponseEntity<DataResponse> execute(Authentication authentication) {
        LOGGER.info("SMART :: Manual execution of transactions job has been triggered.");

        if (UsernamePasswordAuthenticationToken.class.isInstance(authentication)) {
            processSmartTransactionsJob.execute();

            DataResponse dataResponse = new DataResponse();
            dataResponse.setResult(true);
            return new ResponseEntity<>(dataResponse, HttpStatus.OK);
        } else {
            DataResponse dataResponse = new DataResponse();
            dataResponse.setMessage(BASIC_AUTH_REQUIRED);
            dataResponse.setResult(false);
            return new ResponseEntity<>(dataResponse, HttpStatus.UNAUTHORIZED);
        }
    }
}
