package com.vinnu.Customer.Service;

import java.util.Arrays;

//package com.vinnu.Customer.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.vinnu.Customer.Repository.CustomerRepository;
import com.vinnu.Customer.entity.Customer;
import com.vinnu.Customer.vo.Account;
import com.vinnu.Customer.vo.CustomerAccountVO;

@Service
public class CustomerServiceImp implements ICustomerService {

    @Autowired
    private CustomerRepository repo;
    
    @Autowired
    private RestTemplate restTemplate;
    
    

    @Override
    public Customer addCustomer(Customer customer) {
        return repo.save(customer);
    }

    @Override
    public Customer getCustomerById(int customerId) {
        return repo.findById(customerId).orElse(null);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        return repo.save(customer);
    }

    @Override
    public void deleteCustomer(int customerId) {
        repo.deleteById(customerId);
    }
    
    
    @Override
    public CustomerAccountVO getCustomerWithAccounts(
            int customerId) {

        Customer customer =
                repo.findById(customerId)
                    .orElse(null);

        Account[] accounts =
                restTemplate.getForObject(
                        "http://ACCOUNT-SERVICE/api/accounts/getbyCustId/"
                                + customerId,
                        Account[].class);

        return new CustomerAccountVO(
                customer,
                Arrays.asList(accounts));
    }
}