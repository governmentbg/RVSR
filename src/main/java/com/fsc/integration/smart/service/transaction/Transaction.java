package com.fsc.integration.smart.service.transaction;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@Data
public class Transaction {

    private String transactionId;
    private String dealFile;
    private String reportStatus;
    private String dealStatus;
    private String dealRefNumber;
    private String dealId;
    private String executingSubjectLei;
    private Boolean is201465EUDirectiveCompliant;
    private String submitSubjectLei;
    private String buyerLei;
    private String buyerCountry;
    private String buyerFirstName;
    private String buyerLastName;
    private String buyerBirthDate;
    private String buyerRepresentativeLei;
    private String buyerRepresentativeFirstName;
    private String buyerRepresentativeLastName;
    private String buyerRepresentativeBirthDate;
    private String sellerLei;
    private String sellerBranchCountry;
    private String sellerFirstName;
    private String sellerLastName;
    private String sellerBirthDate;
    private String sellerRepresentativeLei;
    private String sellerRepresentativeFirstName;
    private String sellerRepresentativeLastName;
    private String sellerRepresentativeBirthDate;
    private Boolean orderTransmissionIndicator;
    private String buyerAgentLei;
    private String sellerAgentLei;
    private LocalDateTime tradeTime;
    private String tradeAs;
    private BigDecimal amount;
    private String amountCurrency;
    private String nominalChange;
    private BigDecimal price;
    private String priceCurrency;
    private BigDecimal netAmount;
    private String placeMic;
    private String branchCountry;
    private BigDecimal advancePayment;
    private String advancePaymentCurrency;
    private String complexTradeComponentId;
    private String instrumentId;
    private String instrumentName;
    private String instrumentType;
    private String nominal1Currency;
    private String nominal2Currency;
    private BigDecimal priceMultiplier;
    private Boolean baseInstrumentCode;
    private String baseIndex;
    private String baseIndexTerm;
    private String option;
    private BigDecimal exercisePrice;
    private String exercisePriceCurrency;
    private String optionTypeByDate;
    private String maturityDate;
    private String expirationDate;
    private String deliveryType;
    private String investDecisionMediator;
    private String investDecisionBranchCountry;
    private String executionMediator;
    private String executorBranchCountry;
    private String debtReliefIndicator;
    private String shortSaleIndicator;
    private String overTheCounterIndicator;
    private Boolean commodityDerivativesIndicator;
    private Boolean financingWithSecuritiesIndicator;

}