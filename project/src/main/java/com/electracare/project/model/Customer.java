package com.electracare.project.model;

import org.springframework.stereotype.Component;

@Component
public class Customer {

	private int customerId;
    private String name;
    private String address;
    private String contact;
    private String meterNo;
    
    public Customer()
    {
    	super();
    }
	public Customer(int customerId, String name, String address, String contact, String meterNo) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.address = address;
		this.contact = contact;
		this.meterNo = meterNo;
	}


	public int getCustomerId() {
		return customerId;
	}


	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getContact() {
		return contact;
	}


	public void setContact(String contact) {
		this.contact = contact;
	}


	public String getMeterNo() {
		return meterNo;
	}


	public void setMeterNo(String meterNo) {
		this.meterNo = meterNo;
	}
	
	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", name=" + name + ", address=" + address + ", contact=" + contact
				+ ", meterNo=" + meterNo + "]";
	}
    
    
    
    
}
