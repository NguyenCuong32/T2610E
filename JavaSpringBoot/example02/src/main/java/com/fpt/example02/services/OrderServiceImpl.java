package com.fpt.example02.services;

import com.fpt.example02.dto.OrderRequest;
import com.fpt.example02.entities.Order;
import java.util.List;
import com.fpt.example02.repository.IShopRepository;
import org.springframework.stereotype.Service;
import com.fpt.example02.entities.OrderItem;
import com.fpt.example02.entities.Product;
import com.fpt.example02.dto.OrderItemRequest;
import java.util.ArrayList;

@Service
public class OrderServiceImpl implements IOrderService {
    private final IShopRepository repository;

    public OrderServiceImpl(IShopRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Order> findAll(Long customerId, String status) {
        return repository.read().getOrders().stream()
                .filter(o -> customerId == null || o.getCustomerId() == customerId)
                .filter(o -> status == null || o.getStatus().equalsIgnoreCase(status))
                .toList();
    }

    @Override
    public Order findById(long id) {
        return ShopLookup.order(repository.read(), id);
    }

    @Override
    public Order create(OrderRequest request) {
        return repository.update(shop -> {
            ShopLookup.customer(shop, request.getCustomerId());
            if (request.getItems() == null || request.getItems().isEmpty()) {
                throw new IllegalArgumentException("Đơn hàng cần ít nhất một sản phẩm");
            }

            List<OrderItem> items = new ArrayList<>();
            long total = 0;
            for (OrderItemRequest line : request.getItems()) {
                if (line == null || line.getQuantity() <= 0) {
                    throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
                }
                Product product = ShopLookup.product(shop, line.getProductId());
                int quantity = line.getQuantity();
                if (product.getStock() < quantity) {
                    throw new IllegalStateException("Không đủ tồn kho cho " + product.getName());
                }
                product.setStock(product.getStock() - quantity);

                // Lưu giá lúc bán để thay đổi giá sau này không ảnh hưởng đơn cũ.
                long subtotal = Math.multiplyExact(product.getPrice(), quantity);
                total = Math.addExact(total, subtotal);
                items.add(new OrderItem(product.getId(), product.getName(),
                        product.getPrice(), quantity, subtotal));
            }

            long id = shop.getOrders().stream().mapToLong(Order::getId).max().orElse(0) + 1;
            Order order = new Order(id, request.getCustomerId(), items, total, "PENDING");
            shop.getOrders().add(order);
            return order;
        });
    }

    @Override
    public Order cancel(long id) {
        return repository.update(shop -> {
            Order order = ShopLookup.order(shop, id);
            if (!"PENDING".equals(order.getStatus())) {
                throw new IllegalStateException("Đơn hàng đã được xử lý");
            }
            for (OrderItem line : order.getItems()) {
                Product product = ShopLookup.product(shop, line.getProductId());
                product.setStock(Math.addExact(product.getStock(), line.getQuantity()));
            }
            order.setStatus("CANCELLED");
            return order;
        });
    }

    @Override
    public Order complete(long id) {
        return repository.update(shop -> {
            Order order = ShopLookup.order(shop, id);
            if (!"PENDING".equals(order.getStatus())) {
                throw new IllegalStateException("Đơn hàng đã được xử lý");
            }
            order.setStatus("COMPLETED");
            return order;
        });
    }
}
