package com.fpt.example02.controllers;

import com.fpt.example02.dto.OrderRequest;
import com.fpt.example02.entities.Order;
import java.util.List;
import com.fpt.example02.services.IOrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final IOrderService service;

    public OrderController(IOrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<Order> findAll(@RequestParam(required = false) Long customerId, @RequestParam(required = false) String status) {
        return service.findAll(customerId, status);
    }

    @GetMapping("/{id}")
    public Order findById(@PathVariable long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@RequestBody OrderRequest request) {
        return service.create(request);
    }

    @PatchMapping("/{id}/cancel")
    public Order cancel(@PathVariable long id) {
        return service.cancel(id);
    }

    @PatchMapping("/{id}/complete")
    public Order complete(@PathVariable long id) {
        return service.complete(id);
    }
}
