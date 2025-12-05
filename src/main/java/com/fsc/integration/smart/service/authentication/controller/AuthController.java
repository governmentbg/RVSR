package com.fsc.integration.smart.service.authentication.controller;

import com.fsc.integration.smart.service.authentication.dto.TokenResponse;
import com.fsc.integration.smart.service.authentication.service.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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
public class AuthController {

    private final TokenService tokenService;

    private static final String BASIC_AUTH_REQUIRED = "Basic authentication required!";

    public AuthController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @Operation(hidden = true, description = "${token.operation.description}", summary = "${token.operation.summary}",
            responses = {
                @ApiResponse(responseCode = "200", description = "Standard response for successful HTTP request."),
                @ApiResponse(responseCode = "401", description = "UNAUTHORIZED - Authorization information is missing or invalid"),
                @ApiResponse(responseCode = "403", description = "FORBIDDEN - User has no rights to access this resource")
            })
    @PostMapping("/token")
    public ResponseEntity<TokenResponse> token(Authentication authentication) {

        if (UsernamePasswordAuthenticationToken.class.isInstance(authentication)) {
            String[] arr = tokenService.generateToken(authentication);

            TokenResponse tokenResponse = new TokenResponse();

            tokenResponse.setAuthenticated(authentication.isAuthenticated());
            tokenResponse.setToken(arr[0]);
            tokenResponse.setExpiresIn(arr[1]);

            return ResponseEntity.ok().body(tokenResponse);

        } else {

            TokenResponse tokenResponse = new TokenResponse();

            tokenResponse.setAuthenticated(false);
            tokenResponse.setToken(null);
            tokenResponse.setExpiresIn(null);
            tokenResponse.setMessage(BASIC_AUTH_REQUIRED);

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(tokenResponse);
        }
    }
}
