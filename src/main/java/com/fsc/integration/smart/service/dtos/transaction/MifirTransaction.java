package com.fsc.integration.smart.service.dtos.transaction;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class MifirTransaction {

    private String transactionId;
    private String isin;
    private String buyerLei;
    private String sellerLei;
}
