package com.example.generated.service;

import com.example.generated.dto.OrderRequest;
import com.example.generated.model.Order;
import com.example.generated.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order create(OrderRequest request) {
        Order entity = new Order();


        entity.setOrderId(request.getOrderId());

        entity.setCustomerId(request.getCustomerId());

        entity.setAmount(request.getAmount());

        entity.setCurrency(request.getCurrency());

        entity.setNotes(request.getNotes());


        return repository.save(entity);
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Optional<Order> findById(String id) {
        return repository.findById(id);
    }
}
