package com.fsc.integration.smart.service.dtos;

import com.fsc.integration.smart.service.validator.CustomNotEmpty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class EsmaShortRequest {

    @Valid
    @NotNull(message = "{not-null.message}")
    @Schema(description = "${esma-short.context}")
    private EsmaShortContext context;
    @Valid
    @CustomNotEmpty
    @Schema(description = "${esma-short.data}")
    private List<EsmaShortData> data;

    public EsmaShortRequest() {
    }

    public EsmaShortContext getContext() {
        return context;
    }

    public void setContext(EsmaShortContext context) {
        this.context = context;
    }

    public List<EsmaShortData> getData() {
        return data;
    }

    public void setData(List<EsmaShortData> data) {
        this.data = data;
    }
}
