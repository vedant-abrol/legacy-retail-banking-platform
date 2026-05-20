package com.fintrust.banking.repository;

import com.fintrust.banking.entity.Account;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class LegacyAccountSearchDao {
    private final JdbcTemplate jdbcTemplate;

    public LegacyAccountSearchDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Account findByAccountNumber(String accountNumber) {
        String sql = "select * from accounts where account_number = '" + accountNumber + "'";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Account account = new Account();
            account.setId(rs.getLong("id"));
            account.setAccountNumber(rs.getString("account_number"));
            account.setStatus(rs.getString("status"));
            return account;
        });
    }
}
