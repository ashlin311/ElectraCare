package com.electracare.project.controller;

import com.electracare.project.model.ServiceRequest;
import com.electracare.project.service.CustomerService;
import com.electracare.project.service.ServiceRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/servicerequest")
public class ServiceRequestController {

    private final ServiceRequestService requestService;
    private final CustomerService customerService;
    
    public ServiceRequestController(ServiceRequestService requestService, CustomerService customerService) {
        this.requestService = requestService;
		this.customerService = customerService;
    }

    @GetMapping
    public String listRequests(Model model) {
        model.addAttribute("serviceRequest", requestService.getAllRequests());
        return "servicerequest/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("serviceRequest", new ServiceRequest());
        model.addAttribute("customers", customerService.getAllCustomers());
        return "servicerequest/add";
    }

    @PostMapping("/add")
    public String addRequest(@ModelAttribute ServiceRequest request) {
        requestService.addRequest(request);
        return "redirect:/servicerequest";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("serviceRequest", requestService.getRequestById(id));
        return "servicerequest/edit";
    }

    @PostMapping("/update")
    public String updateRequest(@ModelAttribute ServiceRequest request) {
        requestService.updateRequest(request);
        return "redirect:/servicerequest";
    }

    @GetMapping("/delete/{id}")
    public String deleteRequest(@PathVariable int id) {
        requestService.deleteRequest(id);
        return "redirect:/servicerequest";
    }
}

