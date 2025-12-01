package com.electracare.project.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

@Component
public class Bill {

	private int billId;
    private Integer customerId;
    private double unitsConsumed;
    private double amount;
    
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dueDate;
    
	public Bill() {
		super();
	}

	public Bill(int billId, int customerId, double unitsConsumed, double amount, Date dueDate) {
		super();
		this.billId = billId;
		this.customerId = customerId;
		this.unitsConsumed = unitsConsumed;
		this.amount = amount;
		this.dueDate = dueDate;
	}

	public int getBillId() {
		return billId;
	}

	public void setBillId(int billId) {
		this.billId = billId;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public double getUnitsConsumed() {
		return unitsConsumed;
	}

	public void setUnitsConsumed(double unitsConsumed) {
		this.unitsConsumed = unitsConsumed;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	@Override
	public String toString() {
		return "Bill [billId=" + billId + ", customerId=" + customerId + ", unitsConsumed=" + unitsConsumed
				+ ", amount=" + amount + ", dueDate=" + dueDate + "]";
	}
    
	
    
}
