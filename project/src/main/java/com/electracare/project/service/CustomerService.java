package com.electracare.project.service;

import com.electracare.project.dao.CustomerDAO;
import com.electracare.project.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerDAO customerDAO;

    public CustomerService(CustomerDAO customerDAO) {
        this.customerDAO = customerDAO;
    }

    // Create
    public void addCustomer(Customer customer) {
        customerDAO.addCustomer(customer);
    }

    // Read all
    public List<Customer> getAllCustomers() {
        return customerDAO.getAllCustomers();
    }

    // Read by ID
    public Customer getCustomerById(int id) {
        return customerDAO.getCustomerById(id);
    }

    // Update
    public void updateCustomer(Customer customer) {
        customerDAO.updateCustomer(customer);
    }

    // Delete
    public void deleteCustomer(int id) {
        customerDAO.deleteCustomer(id);
    }
}
