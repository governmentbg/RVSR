package com.fsc.integration.smart.service.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDateTime;

public class EmissionData {

    @Schema(description = "${emission.data.isin}")
    @NotBlank(message = "{not-null.message}")
    //ISO 6166 ISIN. Format: 2(a)9(x)1(n)
    @Pattern(regexp = "[A-Z]{2}([A-Z]|[0-9]){9}[0-9]", message = "{isin.not-valid.message}")
    private String isin;
    @Schema(description = "${emission.data.date-issue}")
    @NotNull(message = "{not-null.message}")
    private LocalDateTime dateIssue;
    @Schema(description = "${emission.data.date-end}")
    @NotNull(message = "{not-null.message}")
    private LocalDateTime dateEnd;
    @Schema(description = "${emission.data.currency-code}")
    @NotBlank(message = "{not-null.message}")
    @Pattern(regexp = "[A-Z]{3}", message = "{currency.not-valid.message}")
    private String currencyCode;

    public String getIsin() {
        return isin;
    }

    public void setIsin(String isin) {
        this.isin = isin;
    }

    public LocalDateTime getDateIssue() {
        return dateIssue;
    }

    public void setDateIssue(LocalDateTime dateIssue) {
        this.dateIssue = dateIssue;
    }

    public LocalDateTime getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(LocalDateTime dateEnd) {
        this.dateEnd = dateEnd;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }
}
