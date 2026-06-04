package com.vinnu.Customer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinnu.Customer.Service.ICustomerService;
import com.vinnu.Customer.entity.Customer;
import com.vinnu.Customer.vo.CustomerAccountVO;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private ICustomerService service;

    @PostMapping("/add")
    public Customer addCustomer(@RequestBody Customer customer) {
        return service.addCustomer(customer);
    }

    @GetMapping("/get/{id}")
    public Customer getCustomerById(@PathVariable int id) {
        return service.getCustomerById(id);
    }

    @GetMapping("/getall")
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @PutMapping("/update")
    public Customer updateCustomer(
            @RequestBody Customer customer) {

        return service.updateCustomer(customer);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(
            @PathVariable int id) {

        service.deleteCustomer(id);

        return "Customer Deleted Successfully";
    }
    
    
    
    @GetMapping("/getCustAndAccs/{id}")
    public CustomerAccountVO getCustAndAccs(@PathVariable int id){
    	
    	return service.getCustomerWithAccounts(id);
    	
    }
    
    
    
   
}