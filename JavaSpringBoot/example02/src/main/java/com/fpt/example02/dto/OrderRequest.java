package com.fpt.example02.dto;

import java.util.List;

public class OrderRequest {
    private long customerId;
    private List<OrderItemRequest> items;

    public OrderRequest() {
    }

    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public List<OrderItemRequest> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }
}
