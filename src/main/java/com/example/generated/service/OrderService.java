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
        // ── Validation ────────────────────────────────────────────────────────












        if (request.getRegion() != null
                && !java.util.List.of("NZ", "AU")
                        .contains(request.getRegion())) {
            throw new IllegalArgumentException(
                    "region: allowed values are [NZ, AU]");
        }





        // ── Map to entity ─────────────────────────────────────────────────────
        Order entity = new Order();




        entity.setOrderId(request.getOrderId());





        entity.setCustomerId(request.getCustomerId());





        // Rule: multi-region GST for amount → finalAmount
        entity.setAmount(request.getAmount());
        Double finalAmount = null;
        if (request.getAmount() != null
                && request.getRegion() != null) {


            if ("NZ".equals(request.getRegion())) {

                finalAmount = Math.round(request.getAmount()
                        * 1.1 * 100.0) / 100.0;


            } else if ("AU".equals(request.getRegion())) {

                finalAmount = Math.round(request.getAmount()
                        * 1.11 * 100.0) / 100.0;

            } else {
                finalAmount = request.getAmount();
            }
        }
        entity.setFinalAmount(finalAmount);





        // Rule: set currency based on region
        String currencyResolved = request.getCurrency();
        if (request.getRegion() != null) {


            if ("NZ".equals(request.getRegion())) {

                currencyResolved = "NZD";


            } else if ("AU".equals(request.getRegion())) {

                currencyResolved = "AUD";

            }
        }
        entity.setCurrency(currencyResolved);





        entity.setNotes(request.getNotes());





        entity.setRegion(request.getRegion());






        return repository.save(entity);
    }

    public List<Order> findAll() {
        return repository.findAll();
    }

    public Optional<Order> findById(String id) {
        return repository.findById(id);
    }
}
