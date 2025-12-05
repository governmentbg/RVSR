package com.fsc.integration.smart.service.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EsmaShortData {

    @Schema(description = "${esma-short.data.issuer-full-name}")
    @NotBlank(message = "{not-null.message}")
    @Size(max = 40, message = "{size.exceeded.message}")
    private String issuerFullName;
    @Schema(description = "${esma-short.data.issuer-country-code}")
    @NotBlank(message = "{not-null.message}")
    @Pattern(regexp = "[A-Z]{2}", message = "{country-code.not-valid.message}")
    private String issuerCountryCode;
    @Schema(description = "${esma-short.data.issuer-code}")
    @NotBlank(message = "{not-null.message}")
    @Pattern(regexp = "[A-Z]{2}", message = "{country-code.not-valid.message}")
    private String issuerCode;
    @Schema(description = "${esma-short.data.position-date}")
    @NotNull(message = "{not-null.message}")
    private LocalDate positionDate;
    @Schema(description = "${esma-short.data.position-amount}")
    @Digits(integer = 19, fraction = 5, message = "{digit.max-size.message}")
    @NotNull(message = "{not-null.message}")
    private BigDecimal positionAmount;
    @Schema(description = "${esma-short.data.position-type}")
    @NotBlank(message = "{not-null.message}")
    @Pattern(regexp = "(DEB|CDS|QSH|DSH)", message = "{position-type.not-valid.message}")
    private String positionType;

    public String getIssuerFullName() {
        return issuerFullName;
    }

    public void setIssuerFullName(String issuerFullName) {
        this.issuerFullName = issuerFullName;
    }

    public String getIssuerCountryCode() {
        return issuerCountryCode;
    }

    public void setIssuerCountryCode(String issuerCountryCode) {
        this.issuerCountryCode = issuerCountryCode;
    }

    public String getIssuerCode() {
        return issuerCode;
    }

    public void setIssuerCode(String issuerCode) {
        this.issuerCode = issuerCode;
    }

    public LocalDate getPositionDate() {
        return positionDate;
    }

    public void setPositionDate(LocalDate positionDate) {
        this.positionDate = positionDate;
    }

    public BigDecimal getPositionAmount() {
        return positionAmount;
    }

    public void setPositionAmount(BigDecimal positionAmount) {
        this.positionAmount = positionAmount;
    }

    public String getPositionType() {
        return positionType;
    }

    public void setPositionType(String positionType) {
        this.positionType = positionType;
    }
}
