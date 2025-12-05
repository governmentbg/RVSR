package com.fsc.integration.smart.service.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

public class DataResponse {

    @Schema(description = "${data.result}")
    @JsonProperty("result")
    private boolean result;
    @Schema(description = "${data.message}")
    @JsonProperty("message")
    private String message;

    public DataResponse() {
    }

    public DataResponse(boolean result, String message) {
        this.result = result;
        this.message = message;
    }

    public boolean isResult() {
        return result;
    }

    public void setResult(boolean result) {
        this.result = result;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
