package com.fsc.integration.smart.service.db;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.IsoFields;

@Repository
public class ReportDbService {

    private static final Logger log = LoggerFactory.getLogger(ReportDbService.class);

    private static final String GET_SYSTEM_USER_ID = "";

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public ReportDbService(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public Long saveServiceRequest(String json, Long requestTypeId, LocalDate fromDate, LocalDate toDate) {
        String requestNumber = null;

        // There is no ID dedicated for the system user. It may vary based on environment.
        // As 'USERNAME' column is not unique. Potentially we might have a case where there are more the 1 records with 'system' username.
        Long systemUserId = null;
        try {
            systemUserId = jdbcTemplate.getJdbcTemplate().queryForObject(GET_SYSTEM_USER_ID, Long.class);
        } catch (Exception e) {
            log.error("System user id not found.", e);
        }

        KeyHolder keyHolder = new GeneratedKeyHolder();
        try {
            Long finalSystemUserId = systemUserId;
            jdbcTemplate.getJdbcTemplate().update(con -> null,keyHolder);
        } catch (Exception ex) {
            throw ex;
        }

        return keyHolder.getKey() != null ? keyHolder.getKey().longValue() : 0L;
    }
}
