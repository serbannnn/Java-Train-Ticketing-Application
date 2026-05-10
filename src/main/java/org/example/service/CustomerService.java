package org.example.service;

import org.example.model.Customer;
import org.example.repository.CustomerRepository;
import org.example.util.IdGenerator;

import java.util.List;

public class CustomerService {
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }
    public Customer registerCustomer(String name, String email){
        String id = IdGenerator.generatrCustomerId();
        Customer customer = new Customer(id, name, email);
        customerRepository.add(id, customer);
        return customer;
    }
    public Customer findById(String id){
        return customerRepository.findById(id);
    }
    public Customer findByEmail(String email){
        return customerRepository.findByEmail(email);
    }
    public List<Customer> findAll(){
        return customerRepository.findAll();
    }

}
