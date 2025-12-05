package com.fsc.integration.smart.service.services;

import com.fsc.integration.smart.service.dtos.EsmaShortRequest;
import com.fsc.integration.smart.service.dtos.EmissionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SmartServiceImpl implements SmartService {

    private static final Logger log = LoggerFactory.getLogger(SmartServiceImpl.class);

    private final ServiceRequestService serviceRequestService;

    public SmartServiceImpl(ServiceRequestService serviceRequestService) {
        this.serviceRequestService = serviceRequestService;
    }

    @Override
    public void processEsmaShort(EsmaShortRequest request) {

        Long serviceRequestId = serviceRequestService.createServiceRequest(request);
        log.info("Service request {} has been created." ,serviceRequestId);
        serviceRequestService.processServiceRequest(serviceRequestId);
        log.info("Service request {} has been processed successfully." ,serviceRequestId);
    }

    @Override
    public void processEmission(EmissionRequest emissionRequest) {
        Long serviceRequestId = serviceRequestService.createServiceRequest(emissionRequest);
        log.info("Service request {} has been created." ,serviceRequestId);
        serviceRequestService.processServiceRequest(serviceRequestId);
        log.info("Service request {} has been processed successfully." ,serviceRequestId);
    }
}
