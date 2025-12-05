package com.fsc.integration.smart.service.transaction;

import com.fsc.integration.smart.service.dtos.transaction.TransactionResponse;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Service("transactionDbHelper")
class TransactionDbHelper  {

    private static final String SELECT_FROM_V_MIFIR_TRANSACTIONS_MESSAGE = "";

    private static final String INSERT_INTO_MIFIR_TRAN_SMART_STATUS_MESSAGE = "";

    private JdbcTemplate jdbcTemplate;

    public TransactionDbHelper(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Transaction> getMifirTransactions() {
        return jdbcTemplate.query(SELECT_FROM_V_MIFIR_TRANSACTIONS_MESSAGE, new MifirTransactionsRowMapper());
    }

    public void createMifirTransStatus(TransactionResponse response) {

        Timestamp now = Timestamp.valueOf(LocalDateTime.now());

        jdbcTemplate.batchUpdate(INSERT_INTO_MIFIR_TRAN_SMART_STATUS_MESSAGE, new BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int row) throws SQLException {
                ps.setLong(1, Long.valueOf(response.getMifirTransactions().get(row).getTransactionId()));
                ps.setString(2, response.getMifirTransactions().get(row).getBuyerLei());
                ps.setString(3, response.getMifirTransactions().get(row).getSellerLei());
                ps.setString(4, response.getMifirTransactions().get(row).getIsin());
                ps.setBoolean(5, response.getResult());
                ps.setString(6, response.getMessage());
                ps.setTimestamp(7, now);
            }

            @Override
            public int getBatchSize() {
                return response.getMifirTransactions().size();
            }
        });
    }
}
