package com.fsc.integration.smart.service.configuration.logging;

import jakarta.annotation.PostConstruct;
import org.slf4j.MDC;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.web.client.RestTemplateCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;

@Configuration
public class LoggingConfiguration {

    private final ObjectProvider<RestTemplate> objectProvider;

    public LoggingConfiguration(ObjectProvider<RestTemplate> objectProvider) {
        this.objectProvider = objectProvider;
    }

    @Bean
    public LoggingAspect loggingAspect() {
        return new LoggingAspect();
    }

    @Bean
    public CorrelationIdLoggingFilter correlationIdLoggingFilter() {
        return new CorrelationIdLoggingFilter();
    }

    @PostConstruct
    void postConstruct() {
        RestTemplateCustomizer restTemplateCustomizer = restTemplateCustomizer();
        objectProvider.orderedStream().forEach(restTemplateCustomizer::customize);
    }

    public RestTemplateCustomizer restTemplateCustomizer() {
        return restTemplate -> {
            var interceptors = new ArrayList<>(restTemplate.getInterceptors());
            interceptors.add((request, body, execution) -> {
                request.getHeaders().add(CorrelationIdLoggingFilter.CORRELATION_ID, MDC.get(CorrelationIdLoggingFilter.CORRELATION_ID));
                return execution.execute(request, body);
            });
            restTemplate.setInterceptors(interceptors);
        };
    }
}
