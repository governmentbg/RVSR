package com.fsc.integration.smart.service.controllers;

import com.fsc.integration.smart.service.dtos.DataResponse;
import com.fsc.integration.smart.service.dtos.EsmaShortRequest;
import com.fsc.integration.smart.service.dtos.EmissionRequest;
import com.fsc.integration.smart.service.services.SmartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
@SecurityRequirement(name = "Bearer Authentication")
@Validated
public class SmartController {

    private static final Logger log = LoggerFactory.getLogger(SmartController.class);

    private static final String BEARER_TOKEN_NOT_FOUND = "Bearer token not found!";

    private final SmartService smartService;

    public SmartController(SmartService smartService) {
        this.smartService = smartService;
    }

    @Operation(description = "${esma-short.operation.description}", summary = "${esma-short.operation.summary}",
            responses = {
                @ApiResponse(responseCode = "200", description = "Standard response for successful HTTP request."),
                @ApiResponse(responseCode = "400", description = "BAD REQUEST - Invalid model provided"),
                @ApiResponse(responseCode = "401", description = "UNAUTHORIZED - Authorization information is missing or invalid")
            })
    @PostMapping(path = "/esma-short")
    public ResponseEntity<DataResponse> createServiceRequest(
            Authentication authentication, @RequestBody(required = true, description = "${esma-short.request.description}")
            @Valid @NotNull @org.springframework.web.bind.annotation.RequestBody EsmaShortRequest request) {
        if (JwtAuthenticationToken.class.isInstance(authentication)) {
            smartService.processEsmaShort(request);
            DataResponse esmaShortDataResponse = new DataResponse();
            esmaShortDataResponse.setResult(true);

            return new ResponseEntity<DataResponse>(esmaShortDataResponse, HttpStatus.OK);
        } else {
            return getDataResponseResponseEntity();
        }
    }


    @Operation(description = "${emission.operation.description}", summary = "${emission.operation.summary}",
            responses = {
                @ApiResponse(responseCode = "200", description = "Standard response for successful HTTP request."),
                @ApiResponse(responseCode = "400", description = "BAD REQUEST - Invalid model provided"),
                @ApiResponse(responseCode = "401", description = "UNAUTHORIZED - Authorization information is missing or invalid")
            })
    @PostMapping(path = "/emission")
    public ResponseEntity<DataResponse> createEmissionRequest(
            Authentication authentication, @RequestBody(required = true, description = "${emission.request.description}")
            @Valid @NotNull @org.springframework.web.bind.annotation.RequestBody EmissionRequest request) {

        if (JwtAuthenticationToken.class.isInstance(authentication)) {
            smartService.processEmission(request);

            DataResponse dataResponse = new DataResponse();
            dataResponse.setResult(true);

            return new ResponseEntity<DataResponse>(dataResponse, HttpStatus.OK);
        } else {
            return getDataResponseResponseEntity();
        }

    }

    private ResponseEntity<DataResponse> getDataResponseResponseEntity() {
        DataResponse dataResponse = new DataResponse();

        dataResponse.setResult(false);
        dataResponse.setMessage(BEARER_TOKEN_NOT_FOUND);

        return new ResponseEntity<DataResponse>(dataResponse, HttpStatus.UNAUTHORIZED);
    }
}
