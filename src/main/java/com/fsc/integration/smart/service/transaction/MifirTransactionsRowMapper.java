package com.fsc.integration.smart.service.transaction;

import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class MifirTransactionsRowMapper implements RowMapper<Transaction> {

    private static final String TRANSACTION_ID = "TRANSACTIONID";
    private static final String DEAL_ID = "DEAL_ID";
    private static final String DEAL_FILE = "DEAL_FILE";
    private static final String DEAL_STATUS = "DEAL_STATUS";
    private static final String REPORT_STATUS = "REPORT_STATUS";
    private static final String DEAL_REFNUMBER = "DEAL_REFNUMBER";
    private static final String EXECUTING_SUBJECT_LEI = "EXECUTING_SUBJECT_LEI";
    private static final String DIRECTIVE_2014_65_EU = "DIRECTIVE_2014_65_EU";
    private static final String SUBMIT_SUBJECT_LEI = "SUBMIT_SUBJECT_LEI";
    private static final String BUYER_LEI = "BUYER_LEI";
    private static final String BUYER_COUNTRY = "BUYER_COUNTRY";
    private static final String BUYER_FIRSTNAME = "BUYER_FIRSTNAME";
    private static final String BUYER_LASTNAME = "BUYER_LASTNAME";
    private static final String BUYER_BIRTHDATE = "BUYER_BIRTHDATE";
    private static final String BUYER_REPRESENTER_LEI = "BUYER_REPRESENTER_LEI";
    private static final String BUYER_REPRESENTER_FIRSTNAME = "BUYER_REPRESENTER_FIRSTNAME";
    private static final String BUYER_REPRESENTER_LASTNAME = "BUYER_REPRESENTER_LASTNAME";
    private static final String BUYER_REPRESENTER_BIRTHDATE = "BUYER_REPRESENTER_BIRTHDATE";
    private static final String SELLER_LEI = "SELLER_LEI";
    private static final String SELLER_BRANCH_COUNTRY = "SELLER_BRANCH_COUNTRY";
    private static final String SELLER_FIRSTNAME = "SELLER_FIRSTNAME";
    private static final String SELLER_LASTNAME = "SELLER_LASTNAME";
    private static final String SELLER_BIRTHDATE = "SELLER_BIRTHDATE";
    private static final String SELLER_REPRESENTER_LEI = "SELLER_REPRESENTER_LEI";
    private static final String SELLER_REPRESENTER_FIRSTNAME = "SELLER_REPRESENTER_FIRSTNAME";
    private static final String SELLER_REPRESENTER_LASTNAME = "SELLER_REPRESENTER_LASTNAME";
    private static final String SELLER_REPRESENTER_BIRTHDATE = "SELLER_REPRESENTER_BIRTHDATE";
    private static final String ORDER_TRANSMISSION_INDICATOR = "ORDER_TRANSMISSION_INDICATOR";
    private static final String BUYER_AGENT_LEI = "BUYER_AGENT_LEI";
    private static final String SELLER_AGENT_LEI = "SELLER_AGENT_LEI";
    private static final String TRADE_TIME = "TRADE_TIME";
    private static final String TRADE_AS = "TRADE_AS";
    private static final String AMOUNT = "AMOUNT";
    private static final String AMOUNT_CURRENCY = "AMOUNT_CURRENCY";
    private static final String NOMINAL_CHANGE = "NOMINAL_CHANGE";
    private static final String PRICE = "PRICE";
    private static final String PRICE_CURRENCY = "PRICE_CURRENCY";
    private static final String NET_AMOUNT = "NET_AMOUNT";
    private static final String PLACE_MIC = "PLACE_MIC";
    private static final String BRANCH_COUNTRY = "BRANCH_COUNTRY";
    private static final String ADVANCE_PAYMENT = "ADVANCE_PAYMENT";
    private static final String ADVANCE_PAYMENT_CURRENCY = "ADVANCE_PAYMENT_CURRENCY";
    private static final String COMPLEXTRADE_COMPONENT_ID = "COMPLEXTRADE_COMPONENT_ID";
    private static final String INSTRUMENT_ID = "INSTRUMENT_ID";
    private static final String INSTRUMENT_NAME = "INSTRUMENT_NAME";
    private static final String INSTRUMENT_TYPE = "INSTRUMENT_TYPE";
    private static final String NOMINAL_1_CURRENCY = "NOMINAL_1_CURRENCY";
    private static final String NOMINAL_2_CURRENCY = "NOMINAL_2_CURRENCY";
    private static final String PRICE_MULTIPLIER = "PRICE_MULTIPLIER";
    private static final String BASE_INSTRUMENT_CODE = "BASE_INSTRUMENT_CODE";
    private static final String BASE_INDEX = "BASE_INDEX";
    private static final String BASE_INDEX_TERM = "BASE_INDEX_TERM";
    private static final String OPTION_TYPE = "OPTION_TYPE";
    private static final String EXERCISE_PRICE = "EXERCISE_PRICE";
    private static final String MATURITY_DATE = "MATURITY_DATE";
    private static final String EXPIRATION_DATE = "EXPIRATION_DATE";
    private static final String DELIVERY_TYPE = "DELIVERY_TYPE";
    private static final String INVEST_DECISION_MEDIATOR = "INVEST_DECISION_MEDIATOR";
    private static final String INVEST_DECISION_BRANCH_COUNTRY = "INVEST_DECISION_BRANCH_COUNTRY";
    private static final String EXECUTION_MEDIATOR = "EXECUTION_MEDIATOR";
    private static final String EXECUTOR_BRANCH_COUNTRY = "EXECUTOR_BRANCH_COUNTRY";
    private static final String DEBT_RELIEF_INDICATOR = "DEBT_RELIEF_INDICATOR";
    private static final String SHORT_SALE_INDICATOR = "SHORT_SALE_INDICATOR";
    private static final String OVERTHECOUNTER_INDICATOR = "OVERTHECOUNTER_INDICATOR";
    private static final String COMMODITY_DERIVATES_INDICATOR = "COMMODITY_DERIVATES_INDICATOR";
    private static final String FINANCING_WITHSECURITRIES_INDICATOR = "FINANCING_WITHSECURITRIES_INDICATOR";

    @SuppressWarnings("checkstyle:methodLength")
    @Override
    public Transaction mapRow(ResultSet rs, int rowNum) throws SQLException {
        Transaction transaction = new Transaction();

        transaction.setTransactionId(rs.getString(TRANSACTION_ID));

        transaction.setDealId(rs.getString(DEAL_ID));
        transaction.setDealFile(rs.getString(DEAL_FILE));
        transaction.setDealStatus(rs.getString(DEAL_STATUS));
        transaction.setReportStatus(rs.getString(REPORT_STATUS));
        transaction.setDealRefNumber(rs.getString(DEAL_REFNUMBER));

        transaction.setExecutingSubjectLei(rs.getString(EXECUTING_SUBJECT_LEI));
        transaction.setIs201465EUDirectiveCompliant(rs.getBoolean(DIRECTIVE_2014_65_EU));
        transaction.setSubmitSubjectLei(rs.getString(SUBMIT_SUBJECT_LEI));

        transaction.setBuyerLei(rs.getString(BUYER_LEI));
        transaction.setBuyerCountry(rs.getString(BUYER_COUNTRY));
        transaction.setBuyerFirstName(rs.getString(BUYER_FIRSTNAME));
        transaction.setBuyerLastName(rs.getString(BUYER_LASTNAME));
        transaction.setBuyerBirthDate(rs.getString(BUYER_BIRTHDATE));

        transaction.setBuyerRepresentativeLei(rs.getString(BUYER_REPRESENTER_LEI));
        transaction.setBuyerFirstName(rs.getString(BUYER_REPRESENTER_FIRSTNAME));
        transaction.setBuyerRepresentativeLastName(rs.getString(BUYER_REPRESENTER_LASTNAME));
        transaction.setBuyerRepresentativeBirthDate(rs.getString(BUYER_REPRESENTER_BIRTHDATE));

        transaction.setSellerLei(rs.getString(SELLER_LEI));
        transaction.setSellerBranchCountry(rs.getString(SELLER_BRANCH_COUNTRY));
        transaction.setSellerFirstName(rs.getString(SELLER_FIRSTNAME));
        transaction.setSellerLastName(rs.getString(SELLER_LASTNAME));
        transaction.setSellerBirthDate(rs.getString(SELLER_BIRTHDATE));

        transaction.setSellerRepresentativeLei(rs.getString(SELLER_REPRESENTER_LEI));
        transaction.setSellerFirstName(rs.getString(SELLER_REPRESENTER_FIRSTNAME));
        transaction.setSellerRepresentativeLastName(rs.getString(SELLER_REPRESENTER_LASTNAME));
        transaction.setSellerRepresentativeBirthDate(rs.getString(SELLER_REPRESENTER_BIRTHDATE));

        transaction.setOrderTransmissionIndicator(rs.getBoolean(ORDER_TRANSMISSION_INDICATOR));
        transaction.setBuyerAgentLei(rs.getString(BUYER_AGENT_LEI));
        transaction.setSellerAgentLei(rs.getString(SELLER_AGENT_LEI));

        transaction.setTradeTime(rs.getTimestamp(TRADE_TIME).toLocalDateTime());
        transaction.setTradeAs(rs.getString(TRADE_AS));
        transaction.setAmount(rs.getBigDecimal(AMOUNT));
        transaction.setAmountCurrency(rs.getString(AMOUNT_CURRENCY));
        transaction.setNominalChange(rs.getString(NOMINAL_CHANGE));
        transaction.setPrice(rs.getBigDecimal(PRICE));
        transaction.setPriceCurrency(rs.getString(PRICE_CURRENCY));
        transaction.setNetAmount(rs.getBigDecimal(NET_AMOUNT));
        transaction.setPlaceMic(rs.getString(PLACE_MIC));
        transaction.setBranchCountry(rs.getString(BRANCH_COUNTRY));
        transaction.setAdvancePayment(rs.getBigDecimal(ADVANCE_PAYMENT));
        transaction.setAdvancePaymentCurrency(rs.getString(ADVANCE_PAYMENT_CURRENCY));
        transaction.setComplexTradeComponentId(rs.getString(COMPLEXTRADE_COMPONENT_ID));

        transaction.setInstrumentId(rs.getString(INSTRUMENT_ID));
        transaction.setInstrumentName(rs.getString(INSTRUMENT_NAME));

        transaction.setInstrumentType(rs.getString(INSTRUMENT_TYPE));
        transaction.setNominal1Currency(rs.getString(NOMINAL_1_CURRENCY));
        transaction.setNominal2Currency(rs.getString(NOMINAL_2_CURRENCY));
        transaction.setPriceMultiplier(rs.getBigDecimal(PRICE_MULTIPLIER));
        transaction.setBaseInstrumentCode(rs.getBoolean(BASE_INSTRUMENT_CODE));
        transaction.setNetAmount(rs.getBigDecimal(BASE_INDEX));
        transaction.setBaseIndex(rs.getString(BASE_INDEX_TERM));
        transaction.setOption(rs.getString(OPTION_TYPE));
        transaction.setExercisePrice(rs.getBigDecimal(EXERCISE_PRICE)); //STRING MAYBE???
        transaction.setMaturityDate(rs.getString(MATURITY_DATE));
        transaction.setExpirationDate(rs.getString(EXPIRATION_DATE));
        transaction.setDeliveryType(rs.getString(DELIVERY_TYPE));
        transaction.setInvestDecisionMediator(rs.getString(INVEST_DECISION_MEDIATOR));
        transaction.setInvestDecisionBranchCountry(rs.getString(INVEST_DECISION_BRANCH_COUNTRY));
        transaction.setExecutionMediator(rs.getString(EXECUTION_MEDIATOR));
        transaction.setExecutorBranchCountry(rs.getString(EXECUTOR_BRANCH_COUNTRY));
        transaction.setDebtReliefIndicator(rs.getString(DEBT_RELIEF_INDICATOR));
        transaction.setShortSaleIndicator(rs.getString(SHORT_SALE_INDICATOR));
        transaction.setOverTheCounterIndicator(rs.getString(OVERTHECOUNTER_INDICATOR));
        transaction.setCommodityDerivativesIndicator(rs.getBoolean(COMMODITY_DERIVATES_INDICATOR));
        transaction.setFinancingWithSecuritiesIndicator(rs.getBoolean(FINANCING_WITHSECURITRIES_INDICATOR));

        return transaction;
    }

    private LocalDateTime parseDate(String date) {
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern("M/d/yyyy h:mm a")
                .toFormatter();

        return LocalDateTime.parse(date, formatter);
    }
}
