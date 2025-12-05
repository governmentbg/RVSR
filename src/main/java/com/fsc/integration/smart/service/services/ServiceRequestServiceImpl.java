package com.fsc.integration.smart.service.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fsc.integration.smart.service.db.ReportDbService;
import com.fsc.integration.smart.service.dtos.EsmaShortRequest;
import com.fsc.integration.smart.service.dtos.EmissionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ServiceRequestServiceImpl implements ServiceRequestService {

    private static final Logger log = LoggerFactory.getLogger(ServiceRequestServiceImpl.class);

    private final ReportDbService reportDbService;
    private final DocumentIntegrationService documentIntegrationService;
    private final ObjectMapper objectMapper;

    public ServiceRequestServiceImpl(ReportDbService reportDbService,
                                     DocumentIntegrationService documentIntegrationService,
                                     ObjectMapper objectMapper) {
        this.reportDbService = reportDbService;
        this.documentIntegrationService = documentIntegrationService;
        this.objectMapper = objectMapper;
    }

    @Override
    public Long createServiceRequest(EsmaShortRequest esmaShortRequest) {
        log.info("SMART :: Creating Service Request.");

        String requestDataJson = getRequestDataJson(esmaShortRequest);

        Long requestId = reportDbService.saveServiceRequest(
                requestDataJson,
                3700L,
                esmaShortRequest.getContext().getFromDate().toLocalDate(),
                esmaShortRequest.getContext().getToDate().toLocalDate());

        return requestId;
    }

    @Override
    public Long createServiceRequest(EmissionRequest emissionRequest) {
        log.info("SMART :: Creating Service Request.");

        String requestDataJson = getRequestDataJson(emissionRequest);

        Long requestId = reportDbService.saveServiceRequest(
                requestDataJson,
                3701L,
                emissionRequest.getDateCreated().toLocalDate(),
                emissionRequest.getDateCreated().toLocalDate());

        return requestId;
    }

    @Override
    public void processServiceRequest(Long serviceRequestId) {
        log.info("SMART :: Processing SR with ID {}.", serviceRequestId);
        try {
            documentIntegrationService.processSr(serviceRequestId);
        } catch (Exception e) {
            log.error("SMART :: Could not notify document service for service request {}.", serviceRequestId);
            throw e;
        }
    }

    private String getRequestDataJson(Object request) {
        log.info("SMART :: Preparing JSON.");
        String requestDataJson = null;
        try {
            requestDataJson = objectMapper.writeValueAsString(request);
        } catch (JsonProcessingException e) {
            log.error("SMART :: Error while processing JSON.");
            throw new RuntimeException(e);
        }
        return requestDataJson;
    }
}
