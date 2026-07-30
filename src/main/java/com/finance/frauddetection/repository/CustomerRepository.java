package com.finance.frauddetection.repository;

import com.finance.frauddetection.model.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepository {
    private JdbcTemplate jdbcTemplate;
    private RowMapper<Customer> rowMapper = (rs, rowNum) -> new Customer(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("account_number"),
            rs.getString("registered_country")
    );

        public  CustomerRepository(JdbcTemplate jdbcTemplate) {
            this.jdbcTemplate = jdbcTemplate;

        }

        public void addCustomer(Customer customer) {
            String sql = "INSERT INTO customer (name, account_number, registered_country) VALUES (?, ?, ?)";
            jdbcTemplate.update(sql, customer.getName(), customer.getAccountNumber(), customer.getRegisteredCountry());
        }

        public List<Customer> getAll() {
            return jdbcTemplate.query("SELECT * FROM customer", rowMapper);
        }

        public Customer getCustomerById(int id) {
            String sql = "SELECT * FROM customer WHERE id = ?";
            return jdbcTemplate.queryForObject(sql, rowMapper, id);
        }

        public void deleteCustomer(int id) {
            String sql = "DELETE FROM customer WHERE id = ?";
            jdbcTemplate.update(sql, id);
        }
}
