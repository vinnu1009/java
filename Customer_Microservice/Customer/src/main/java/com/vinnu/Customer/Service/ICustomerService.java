package com.vinnu.Customer.Service;

//package com.vinnu.Customer.service;

import java.util.List;

import com.vinnu.Customer.entity.Customer;
import com.vinnu.Customer.vo.CustomerAccountVO;

public interface ICustomerService {

    Customer addCustomer(Customer customer);

    Customer getCustomerById(int customerId);

    List<Customer> getAllCustomers();

    Customer updateCustomer(Customer customer);

    void deleteCustomer(int customerId);
    
    public CustomerAccountVO getCustomerWithAccounts(
            int customerId);
}