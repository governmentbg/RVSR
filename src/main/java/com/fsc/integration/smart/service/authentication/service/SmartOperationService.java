package com.fsc.integration.smart.service.authentication.service;

import org.springdoc.core.service.GenericParameterService;
import org.springdoc.core.service.OperationService;
import org.springdoc.core.service.RequestBodyService;
import org.springdoc.core.service.SecurityService;
import org.springdoc.core.utils.PropertyResolverUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Primary
@Component
public class SmartOperationService extends OperationService {

    private final boolean exposeHidden;

    public SmartOperationService(GenericParameterService parameterBuilder,
                                 RequestBodyService requestBodyService,
                                 SecurityService securityParser,
                                 PropertyResolverUtils propertyResolverUtils,
                                 @Value("${app.expose-hidden}") boolean exposeHidden) {
        super(parameterBuilder, requestBodyService, securityParser, propertyResolverUtils);
        this.exposeHidden = exposeHidden;
    }

    @Override
    public boolean isHidden(Method method) {
        if (exposeHidden) {
            return false;
        }
        return super.isHidden(method);
    }
}
