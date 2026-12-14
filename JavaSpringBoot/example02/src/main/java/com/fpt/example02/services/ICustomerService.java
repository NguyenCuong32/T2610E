package com.fpt.example02.services;

import com.fpt.example02.dto.CustomerRequest;
import com.fpt.example02.entities.Customer;
import java.util.List;

public interface ICustomerService {
    List<Customer> findAll();
    Customer findById(long id);
    Customer create(CustomerRequest request);
    Customer update(long id, CustomerRequest request);
    void delete(long id);
}
