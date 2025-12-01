package com.electracare.project.dao;

import com.electracare.project.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //Create
    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customer(name, address, contact, meter_no) VALUES(?, ?, ?, ?)";
        jdbcTemplate.update(sql, customer.getName(), customer.getAddress(),
                customer.getContact(), customer.getMeterNo());
    }

    // Read all
    public List<Customer> getAllCustomers() {
        String sql = "SELECT * FROM customer";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Customer.class));
    }

    // Read by ID
    public Customer getCustomerById(int id) {
        String sql = "SELECT * FROM customer WHERE customer_id = ?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Customer.class), id);

    }

    // Update
    public void updateCustomer(Customer customer) {
        String sql = "UPDATE customer SET name=?, address=?, contact=?, meter_no=? WHERE customer_id=?";
        jdbcTemplate.update(sql, customer.getName(), customer.getAddress(),
                customer.getContact(), customer.getMeterNo(), customer.getCustomerId());
    }

    // Delete
    public void deleteCustomer(int id) {
        String sql = "DELETE FROM customer WHERE customer_id=?";
        jdbcTemplate.update(sql, id);
    }
}
