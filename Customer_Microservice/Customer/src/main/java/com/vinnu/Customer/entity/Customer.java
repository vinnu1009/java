package com.vinnu.Customer.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Customers")
public class Customer {
	
	@Id
	private int customerId;
	private String customerName;
	private String phone;
	private String address;
	
	


	public Customer() {
//		super();
		// TODO Auto-generated constructor stub
	}


	public Customer(int customerId, String customerName, String phone, String address) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.phone = phone;
		this.address = address;
	}


	public int getCustomerId() {
		return customerId;
	}


	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}


	public String getCustomerName() {
		return customerName;
	}


	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
	


	


	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", phone=" + phone
				+ ", address=" + address + "]";
	}
	
	
	

}