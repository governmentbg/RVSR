package com.fsc.integration.smart.service.dtos.transaction;

import com.fsc.integration.smart.service.transaction.Transaction;
import com.fsc.integration.smart.service.validator.CustomNotEmpty;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class TransactionRequest {

    @Valid
    @CustomNotEmpty
    private List<Transaction> transactions;

}
