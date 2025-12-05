package com.fsc.integration.smart.service.dtos.transaction;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@Data
public class TransactionDto {

    @JsonProperty("deal_File")
    private String dealFile;
    @JsonProperty("reportStatus")
    private String reportStatus;
    @JsonProperty("deal_Status")
    private String dealStatus;
    @JsonProperty("deal_RefNumber")
    private String dealRefNumber;
    @JsonProperty("deal_Id")
    private String dealId;
    @JsonProperty("executing_Subject_Lei")
    private String executingSubjectLei;
    @JsonProperty("directive_2014_65_EU")
    private Boolean is201465EUDirectiveCompliant;
    @JsonProperty("submit_Subject_Lei")
    private String submitSubjectLei;

    @JsonProperty("buyer_Lei")
    private String buyerLei;
    @JsonProperty("buyer_Country")
    private String buyerCountry;
    @JsonProperty("buyer_FirstName")
    private String buyerFirstName;
    @JsonProperty("buyer_LastName")
    private String buyerLastName;
    @JsonFormat(pattern = "YYYY-MM-dd")
    @JsonProperty("buyer_BirthDate")
    private LocalDate buyerBirthDate;

    @JsonProperty("buyer_Representer_Lei")
    private String buyerRepresentativeLei;
    @JsonProperty("buyer_Representer_FirstName")
    private String buyerRepresentativeFirstName;
    @JsonProperty("buyer_Representer_LastName")
    private String buyerRepresentativeLastName;
    @JsonFormat(pattern = "YYYY-MM-dd")
    @JsonProperty("buyer_Representer_BirthDate")
    private LocalDate buyerRepresentativeBirthDate;

    @JsonProperty("seller_Lei")
    private String sellerLei;
    @JsonProperty("seller_Branch_Country")
    private String sellerBranchCountry;
    @JsonProperty("seller_FirstName")
    private String sellerFirstName;
    @JsonProperty("seller_LastName")
    private String sellerLastName;
    @JsonFormat(pattern = "YYYY-MM-dd")
    @JsonProperty("seller_BirthDate")
    private LocalDate sellerBirthDate;

    @JsonProperty("seller_Representer_Lei")
    private String sellerRepresentativeLei;
    @JsonProperty("seller_Representer_FirstName")
    private String sellerRepresentativeFirstName;
    @JsonProperty("seller_Representer_LastName")
    private String sellerRepresentativeLastName;
    @JsonFormat(pattern = "YYYY-MM-dd")
    @JsonProperty("seller_Representer_BirthDate")
    private LocalDate sellerRepresentativeBirthDate;

    @JsonProperty("order_Transmission_Indicator")
    private Boolean orderTransmissionIndicator;
    @JsonProperty("buyer_Agent_Lei")
    private String buyerAgentLei;
    @JsonProperty("seller_Agent_Lei")
    private String sellerAgentLei;

    @JsonProperty("trade_Time")
    @JsonFormat(pattern = "YYYY-MM-dd'T'HH:mm:ss")
    private LocalDateTime tradeTime;
    @JsonProperty("trade_As")
    private String tradeAs;
    @JsonProperty("amount")
    private BigDecimal amount;
    @JsonProperty("amount_Currency")
    private String amountCurrency;
    @JsonProperty("nominal_Change")
    private String nominalChange;
    @JsonProperty("price")
    private BigDecimal price;
    @JsonProperty("price_Currency")
    private String priceCurrency;
    @JsonProperty("net_Amount")
    private BigDecimal netAmount;
    @JsonProperty("place_Mic")
    private String placeMic;
    @JsonProperty("branch_Country")
    private String branchCountry;
    @JsonProperty("advance_Payment")
    private BigDecimal advancePayment;
    @JsonProperty("advance_Payment_Currency")
    private String advancePaymentCurrency;
    @JsonProperty("complexTrade_Component_Id")
    private String complexTradeComponentId;

    @JsonProperty("instrument_Id")
    private String instrumentId;
    @JsonProperty("instrument_Name")
    private String instrumentName;
    @JsonProperty("instrument_Type")
    private String instrumentType;
    @JsonProperty("nominal_1_Currency")
    private String nominal1Currency;
    @JsonProperty("nominal_2_Currency")
    private String nominal2Currency;
    @JsonProperty("price_Multiplier")
    private BigDecimal priceMultiplier;
    @JsonProperty("base_Instrument_Code")
    private String baseInstrumentCode;
    @JsonProperty("base_Index")
    private String baseIndex;
    @JsonProperty("base_Index_Term")
    private String baseIndexTerm;
    @JsonProperty("option")
    private String option;
    @JsonProperty("exercise_Price")
    private BigDecimal exercisePrice;
    @JsonProperty("exercise_Price_Currency")
    private String exercisePriceCurrency;
    @JsonFormat(pattern = "YYYY-MM-dd")
    @JsonProperty("optioType_By_Date")
    private LocalDate optionTypeByDate;
    @JsonFormat(pattern = "YYYY-MM-dd")
    @JsonProperty("maturity_Date")
    private LocalDate maturityDate;
    @JsonFormat(pattern = "YYYY-MM-dd")
    @JsonProperty("expiration_Date")
    private LocalDate expirationDate;
    @JsonProperty("delivery_Type")
    private String deliveryType;

    @JsonProperty("invest_Decision_Mediator")
    private String investDecisionMediator;
    @JsonProperty("invest_Decision_Branch_Country")
    private String investDecisionBranchCountry;
    @JsonProperty("execution_Mediator")
    private String executionMediator;
    @JsonProperty("executor_Branch_Country")
    private String executorBranchCountry;
    @JsonProperty("debt_Relief_Indicator")
    private String debtReliefIndicator;
    @JsonProperty("short_Sale_Indicator")
    private String shortSaleIndicator;
    @JsonProperty("overTheCounter_Indicator")
    private String overTheCounterIndicator;
    @JsonProperty("commodity_Derivates_Indicator")
    private Boolean commodityDerivativesIndicator;
    @JsonProperty("financing_WithSecuritries_Indicator")
    private Boolean financingWithSecuritiesIndicator;
}
