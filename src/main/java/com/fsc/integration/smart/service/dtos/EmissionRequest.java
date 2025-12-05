package com.fsc.integration.smart.service.dtos;

import com.fsc.integration.smart.service.validator.CustomNotEmpty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;
import java.util.List;

public class EmissionRequest {


    @NotNull(message = "{not-null.message}")
    @Schema(example = "2024-08-06T14:35:49.2813969+03:00", type = "string", description = "${emission.date-created}")
    private OffsetDateTime dateCreated;
    @Valid
    @CustomNotEmpty
    @Schema(description = "${emission.data}")
    private List<EmissionData> data;

    public OffsetDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(OffsetDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public List<EmissionData> getData() {
        return data;
    }

    public void setData(List<EmissionData> data) {
        this.data = data;
    }
}
