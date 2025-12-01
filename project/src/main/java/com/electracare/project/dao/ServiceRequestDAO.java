package com.electracare.project.dao;

import com.electracare.project.model.ServiceRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class ServiceRequestDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void addRequest(ServiceRequest request) {
        String sql = "INSERT INTO service_request(customer_id, request_type, status) VALUES(?, ?, ?)";
        jdbcTemplate.update(sql, request.getCustomerId(), request.getRequestType(), request.getStatus());
    }

    public List<ServiceRequest> getAllRequests() {
        String sql = "SELECT * FROM service_request";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(ServiceRequest.class));
    }

    // Fixed version
    public ServiceRequest getRequestById(int id) {
        String sql = "SELECT * FROM service_request WHERE request_id=?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(ServiceRequest.class), id);
    }

    public void updateRequest(ServiceRequest request) {
        String sql = "UPDATE service_request SET customer_id=?, request_type=?, status=? WHERE request_id=?";
        jdbcTemplate.update(sql, request.getCustomerId(), request.getRequestType(),
                request.getStatus(), request.getRequestId());
    }

    public void deleteRequest(int id) {
        String sql = "DELETE FROM service_request WHERE request_id=?";
        jdbcTemplate.update(sql, id);
    }
}

