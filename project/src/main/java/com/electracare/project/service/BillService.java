package com.electracare.project.service;

import com.electracare.project.dao.BillDAO;
import com.electracare.project.model.Bill;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BillService {

    private final BillDAO billDAO;

    public BillService(BillDAO billDAO) {
        this.billDAO = billDAO;
    }

    public void addBill(Bill bill) {
        double ratePerUnit = 6.5; 
        bill.setAmount(bill.getUnitsConsumed() * ratePerUnit);
        billDAO.addBill(bill);
    }

    public List<Bill> getAllBills() {
        return billDAO.getAllBills();
    }

    public Bill getBillById(int id) {
        return billDAO.getBillById(id);
    }

    public void updateBill(Bill bill) {
        billDAO.updateBill(bill);
    }

    public void deleteBill(int id) {
        billDAO.deleteBill(id);
    }
}

