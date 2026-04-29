package com.example.generated.service;

import com.example.generated.dto.CustomerRequest;
import com.example.generated.model.Customer;
import com.example.generated.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public Customer create(CustomerRequest request) {
        Customer entity = new Customer();


        entity.setCustomerId(request.getCustomerId());

        entity.setCustomerName(request.getCustomerName());

        entity.setEmail(request.getEmail());

        entity.setAge(request.getAge());

        entity.setActive(request.getActive());

        entity.setCreatedDate(request.getCreatedDate());


        return repository.save(entity);
    }

    public List<Customer> findAll() {
        return repository.findAll();
    }

    public Optional<Customer> findById(String id) {
        return repository.findById(id);
    }
}
