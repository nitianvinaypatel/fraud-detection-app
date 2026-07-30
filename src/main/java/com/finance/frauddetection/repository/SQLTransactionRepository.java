package com.finance.frauddetection.repository;

import com.finance.frauddetection.model.Transaction;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
@Profile("JDBC")
public class SQLTransactionRepository  implements  ITransactionRepository{

    private JdbcTemplate jdbcTemplate;
    private RowMapper<Transaction> rowMapper  = (rs, rowNumber)-> new Transaction(
            rs.getInt("id"),
            rs.getBigDecimal("amount"),
            rs.getString("txn_country"),
            rs.getTimestamp("txn_timeStamp").toLocalDateTime(),
            rs.getString("status"),
            rs.getInt("customer_id")
    );
    public SQLTransactionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public List<Transaction> findAll() {
        return jdbcTemplate.query("SELECT * FROM transactions ORDER BY txn_timeStamp DESC",rowMapper);
    }

    @Override
    public Transaction findById(int id) {
        return jdbcTemplate.queryForObject("SELECT * FROM transactions WHERE id = ?", rowMapper, id);
    }

    @Override
    public int save(Transaction transaction) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        return jdbcTemplate.update(
                "INSERT INTO transactions (amount, txn_country, txn_timeStamp, status, customer_id) VALUES (?, ?, ?, ?, ?)",
                transaction.getAmount(),
                transaction.getTxnCountry(),
                Timestamp.valueOf(transaction.getTxnTimeStamp()),
                transaction.getStatus(),
                transaction.getCustomerId()
        );
    }

//    @Override
//    public int save(Transaction transaction) {
//        KeyHolder keyHolder = new GeneratedKeyHolder();
//                String sql = "INSERT INTO transactions (amount, txn_country, txn_timeStamp, status, customer_id)" + "VALUES (?, ?, ?, ?, ?)";
//        jdbcTemplate.update(
//                connection -> {
//                    PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
//                    ps.setBigDecimal(1, transaction.getAmount());
//                    ps.setString(2, transaction.getTxnCountry());
//                    ps.setTimestamp(3, Timestamp.valueOf(transaction.getTxnTimeStamp()));
//                    ps.setString(4, transaction.getStatus());
//                    ps.setInt(5, transaction.getCustomerId());
//
//                    return ps;
//                },
//                keyHolder
//        );
//        return keyHolder.getKey().intValue();
//    }

    @Override
    public void update(int id, String status) {
        jdbcTemplate.update("UPDATE transactions SET status = ? WHERE id = ?", status, id);
    }
}
