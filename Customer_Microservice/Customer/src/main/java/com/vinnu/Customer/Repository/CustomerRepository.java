package com.vinnu.Customer.Repository;

//package com.vinnu.Customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vinnu.Customer.entity.Customer;

@Repository
public interface CustomerRepository
        extends JpaRepository<Customer, Integer> {

}
