package com.fpt.example02.services;

import com.fpt.example02.entities.*;
import java.util.NoSuchElementException;

final class ShopLookup {
    private ShopLookup() {
    }

    static String required(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " không được để trống");
        }
        return value.strip();
    }

    static Category category(ShopData shop, long id) {
        return shop.getCategories().stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy danh mục " + id));
    }

    static Product product(ShopData shop, long id) {
        return shop.getProducts().stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy sản phẩm " + id));
    }

    static Customer customer(ShopData shop, long id) {
        return shop.getCustomers().stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy khách hàng " + id));
    }

    static Order order(ShopData shop, long id) {
        return shop.getOrders().stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Không tìm thấy đơn hàng " + id));
    }
}
