package com.electracare.project.controller;

import com.electracare.project.model.Bill;
import com.electracare.project.service.BillService;
import com.electracare.project.service.CustomerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bill")
public class BillController {

    private final CustomerService customerService;
    private final BillService billService;

    public BillController(BillService billService, CustomerService customerService) {
        this.customerService = customerService;
		this.billService = billService;
    }

    @GetMapping
    public String listBills(Model model) {
        model.addAttribute("bills", billService.getAllBills());
        return "bill/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("bill", new Bill());
        model.addAttribute("customers", customerService.getAllCustomers());
        return "bill/add";
    }

    @PostMapping("/add")
    public String addBill(@ModelAttribute Bill bill) {
        billService.addBill(bill);
        
        return "redirect:/bill";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("bill", billService.getBillById(id));
        return "bill/edit";
    }

    @PostMapping("/update")
    public String updateBill(@ModelAttribute Bill bill) {
        billService.updateBill(bill);
        return "redirect:/bill";
    }

    @GetMapping("/delete/{id}")
    public String deleteBill(@PathVariable int id) {
        billService.deleteBill(id);
        return "redirect:/bill";
    }
}

