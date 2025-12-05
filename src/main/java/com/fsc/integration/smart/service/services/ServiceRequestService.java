package com.fsc.integration.smart.service.services;

import com.fsc.integration.smart.service.dtos.EsmaShortRequest;
import com.fsc.integration.smart.service.dtos.EmissionRequest;

public interface ServiceRequestService {
    Long createServiceRequest(EsmaShortRequest esmaShortRequest);

    Long createServiceRequest(EmissionRequest esmaShortRequest);

    void processServiceRequest(Long serviceRequestId);
}
