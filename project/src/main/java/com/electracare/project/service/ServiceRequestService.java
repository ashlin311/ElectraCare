package com.electracare.project.service;

import com.electracare.project.dao.ServiceRequestDAO;
import com.electracare.project.model.ServiceRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceRequestService {

    private final ServiceRequestDAO requestDAO;

    public ServiceRequestService(ServiceRequestDAO requestDAO) {
        this.requestDAO = requestDAO;
    }

    public void addRequest(ServiceRequest request) {
        if (request.getStatus() == null || request.getStatus().isBlank()) {
            request.setStatus("Pending");
        }
        requestDAO.addRequest(request);
    }

    public List<ServiceRequest> getAllRequests() {
        return requestDAO.getAllRequests();
    }

    public ServiceRequest getRequestById(int id) {
        return requestDAO.getRequestById(id);
    }

    public void updateRequest(ServiceRequest request) {
        requestDAO.updateRequest(request);
    }

    public void deleteRequest(int id) {
        requestDAO.deleteRequest(id);
    }
}

