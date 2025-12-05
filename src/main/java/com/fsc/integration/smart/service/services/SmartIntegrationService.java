package com.fsc.integration.smart.service.services;

import com.fsc.integration.smart.service.dtos.transaction.TransactionResponse;
import com.fsc.integration.smart.service.transaction.Transaction;
import org.springframework.http.ResponseEntity;

import java.util.List;


public interface SmartIntegrationService {

    ResponseEntity<TransactionResponse>  sendTransactions(List<Transaction> request);
}
