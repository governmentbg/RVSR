package com.fsc.integration.smart.service.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Service
public class DocumentIntegrationServiceImpl implements DocumentIntegrationService {

    private static final Logger log = LoggerFactory.getLogger(DocumentIntegrationServiceImpl.class);
    private static final String SERVICE_REQUEST_PROCESS_URL = "";

    private final String url;
    @Autowired
    private RestTemplate restTemplate;

    public DocumentIntegrationServiceImpl(@Value("${document.service.host}") String url) {
        this.url = url;
    }

    public void processSr(Long serviceRequestId) {

        UriComponents uriComponents = UriComponentsBuilder.fromUriString(SERVICE_REQUEST_PROCESS_URL)
                .buildAndExpand(Map.of("url", url,"id", serviceRequestId));
        try {
            restTemplate.postForEntity(uriComponents.toUri(), null, Void.class);
        } catch (Exception e) {
            log.error("Could not notify service request {} is accepted.", serviceRequestId, e);
        }
    }
}
