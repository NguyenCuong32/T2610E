package com.fpt.example02.services;

import com.fpt.example02.dto.OrderRequest;
import com.fpt.example02.entities.Order;
import java.util.List;

public interface IOrderService {
    List<Order> findAll(Long customerId, String status);
    Order findById(long id);
    Order create(OrderRequest request);
    Order cancel(long id);
    Order complete(long id);
}
