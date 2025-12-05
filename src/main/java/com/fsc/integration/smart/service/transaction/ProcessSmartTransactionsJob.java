package com.fsc.integration.smart.service.transaction;

import com.fsc.integration.smart.service.dtos.transaction.TransactionResponse;
import com.fsc.integration.smart.service.services.SmartIntegrationService;
import lombok.RequiredArgsConstructor;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.apache.commons.collections4.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
@ConditionalOnProperty(prefix = "smart", name = "processSmartDealsJob.run", havingValue = "true")
public class ProcessSmartTransactionsJob {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProcessSmartTransactionsJob.class);

    @Autowired
    private TransactionDbHelper dbHelper;

    @Autowired
    private SmartIntegrationService smartIntegrationService;

    //This job triggers sending data to SMART as per article 26
    @Scheduled(cron = "${cron.smart.transactions}")
    @SchedulerLock(name = "processSmartTransactionsJob", lockAtLeastFor = "${cron.lock.atleast}", lockAtMostFor = "${cron.lock.atmost}")
    public void execute() {

        LOGGER.info("ProcessSmartDealsJob job start...");

        List<Transaction> transactions = dbHelper.getMifirTransactions();
        LOGGER.info("{} transactions found", transactions.size());
        if (CollectionUtils.isNotEmpty(transactions)) {
            TransactionResponse response =  smartIntegrationService.sendTransactions(transactions).getBody();

            dbHelper.createMifirTransStatus(response);
        }
        LOGGER.info("ProcessSmartDealsJob job end...");
    }
}