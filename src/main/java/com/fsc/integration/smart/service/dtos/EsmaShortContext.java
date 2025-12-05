package com.fsc.integration.smart.service.dtos;

import com.fsc.integration.smart.service.validator.ReportingPeriod;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@ReportingPeriod
public class EsmaShortContext {

    @Schema(description = "${esma-short.context.from-date}")
    @NotNull(message = "{not-null.message}")
    private LocalDateTime fromDate;
    @Schema(description = "${esma-short.context.to-date}")
    @NotNull(message = "{not-null.message}")
    private LocalDateTime toDate;
    @NotNull(message = "{not-null.message}")
    @Schema(example = "2024-08-06T14:35:32.3159666+03:00", type = "string", description = "${esma-short.context.date-created}")
    private OffsetDateTime dateCreated;

    public LocalDateTime getFromDate() {
        return fromDate;
    }

    public void setFromDate(LocalDateTime fromDate) {
        this.fromDate = fromDate;
    }

    public LocalDateTime getToDate() {
        return toDate;
    }

    public void setToDate(LocalDateTime toDate) {
        this.toDate = toDate;
    }

    public OffsetDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(OffsetDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }
}
