package org.example.repository;

import org.example.model.Customer;
import org.example.util.DataPersistenceService;

import javax.xml.crypto.Data;

public class CustomerRepository extends GenericRepository<Customer> {
    public CustomerRepository(DataPersistenceService persistenceService){
        super("data/customers.dat", persistenceService);
    }
    public Customer findByEmail(String email){
        for(Customer customer : findAll()){
            if(customer.getEmail().equalsIgnoreCase(email)){
                return customer;
            }
        }
        return null;
    }
}
