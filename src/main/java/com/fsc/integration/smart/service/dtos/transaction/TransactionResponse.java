package com.fsc.integration.smart.service.dtos.transaction;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TransactionResponse {

    @JsonProperty("result")
    private Boolean result;
    private String message;
    private List<MifirTransaction> mifirTransactions;

}
