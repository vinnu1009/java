package com.vinnu.Customer.vo;

public class Account {

    private int accountId;
    private String accountHolderName;
    private double balance;
    private String accountType;
    private int customerId;
    
    
    
    
    
	public Account() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Account(int accountId, String accountHolderName, double balance, String accountType, int customerId) {
		super();
		this.accountId = accountId;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.accountType = accountType;
		this.customerId = customerId;
	}
	public int getAccountId() {
		return accountId;
	}
	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	@Override
	public String toString() {
		return "Account [accountId=" + accountId + ", accountHolderName=" + accountHolderName + ", balance=" + balance
				+ ", accountType=" + accountType + ", customerId=" + customerId + "]";
	}
	
	
	
    
    
}
