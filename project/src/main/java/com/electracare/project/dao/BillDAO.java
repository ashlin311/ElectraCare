package com.electracare.project.dao;

import com.electracare.project.model.Bill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BillDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void addBill(Bill bill) {
        String sql = "INSERT INTO bill(customer_id, units_consumed, amount, due_date) VALUES(?, ?, ?, ?)";
        jdbcTemplate.update(sql, bill.getCustomerId(), bill.getUnitsConsumed(),
                bill.getAmount(), bill.getDueDate());
    }

    public List<Bill> getAllBills() {
        String sql = "SELECT * FROM bill";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Bill.class));
    }

    public Bill getBillById(int id) {
        String sql = "SELECT * FROM bill WHERE bill_id=?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Bill.class), id);
    }

    public void updateBill(Bill bill) {
        String sql = "UPDATE bill SET customer_id=?, units_consumed=?, amount=?, due_date=? WHERE bill_id=?";
        jdbcTemplate.update(sql, bill.getCustomerId(), bill.getUnitsConsumed(),
                bill.getAmount(), bill.getDueDate(), bill.getBillId());
    }

    public void deleteBill(int id) {
        String sql = "DELETE FROM bill WHERE bill_id=?";
        jdbcTemplate.update(sql, id);
    }
}

