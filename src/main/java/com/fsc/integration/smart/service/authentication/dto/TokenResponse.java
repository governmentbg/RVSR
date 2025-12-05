package com.fsc.integration.smart.service.authentication.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

public class TokenResponse {

    @Schema(description = "${token.authenticated}")
    @JsonProperty("isAuthenticated")
    private boolean authenticated;
    @Schema(description = "${token.token}")
    @JsonProperty("token")
    private String token;
    @Schema(description = "${token.expires.in}")
    @JsonProperty("expiresIn")
    private String expiresIn;
    @Schema(description = "${token.message}")
    @JsonProperty("message")
    private String message;

    public TokenResponse() {
    }

    public TokenResponse(boolean authenticated, String token, String expiresIn, String message) {
        this.authenticated = authenticated;
        this.token = token;
        this.expiresIn = expiresIn;
        this.message = message;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public void setAuthenticated(boolean authenticated) {
        this.authenticated = authenticated;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(String expiresIn) {
        this.expiresIn = expiresIn;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
