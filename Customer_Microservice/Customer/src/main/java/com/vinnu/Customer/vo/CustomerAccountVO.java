package com.vinnu.Customer.vo;

import java.util.List;

import com.vinnu.Customer.entity.Customer;

public class CustomerAccountVO {

	    private Customer customer;
	    private List<Account> accounts;
		public CustomerAccountVO() {
			super();
			// TODO Auto-generated constructor stub
		}
		public CustomerAccountVO(Customer customer, List<Account> accounts) {
			super();
			this.customer = customer;
			this.accounts = accounts;
		}
		public Customer getCustomer() {
			return customer;
		}
		public void setCustomer(Customer customer) {
			this.customer = customer;
		}
		public List<Account> getAccounts() {
			return accounts;
		}
		public void setAccounts(List<Account> accounts) {
			this.accounts = accounts;
		}
		
		
	    
	    
	}


