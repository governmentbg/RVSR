package com.fsc.integration.smart.service.services;

import com.fsc.integration.smart.service.dtos.EsmaShortRequest;
import com.fsc.integration.smart.service.dtos.EmissionRequest;

public interface SmartService {

    void processEsmaShort(EsmaShortRequest esmaShortRequest);

    void processEmission(EmissionRequest emissionRequest);
}
