package com.fpt.example02.services;

import com.fpt.example02.dto.CustomerRequest;
import com.fpt.example02.entities.Customer;
import java.util.List;
import com.fpt.example02.repository.IShopRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements ICustomerService {
    private final IShopRepository repository;

    public CustomerServiceImpl(IShopRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Customer> findAll() {
        return repository.read().getCustomers();
    }

    @Override
    public Customer findById(long id) {
        return ShopLookup.customer(repository.read(), id);
    }

    @Override
    public Customer create(CustomerRequest request) {
        return repository.update(shop -> {
            long id = shop.getCustomers().stream().mapToLong(Customer::getId).max().orElse(0) + 1;
            String name = ShopLookup.required(request.getName(), "Tên");
            String phone = ShopLookup.required(request.getPhone(), "Số điện thoại");
            if (shop.getCustomers().stream().anyMatch(c -> c.getId() != id && c.getPhone().equals(phone))) {
                throw new IllegalStateException("Số điện thoại đã tồn tại");
            }
            Customer item = new Customer(id, name, phone);
            shop.getCustomers().add(item);
            return item;
        });
    }

    @Override
    public Customer update(long id, CustomerRequest request) {
        return repository.update(shop -> {
            Customer item = ShopLookup.customer(shop, id);
            String name = ShopLookup.required(request.getName(), "Tên");
            String phone = ShopLookup.required(request.getPhone(), "Số điện thoại");
            if (shop.getCustomers().stream().anyMatch(c -> c.getId() != id && c.getPhone().equals(phone))) {
                throw new IllegalStateException("Số điện thoại đã tồn tại");
            }
            item.setName(name);
            item.setPhone(phone);
            return item;
        });
    }

    @Override
    public void delete(long id) {
        repository.update(shop -> {
            Customer item = ShopLookup.customer(shop, id);
            if (shop.getOrders().stream().anyMatch(o -> o.getCustomerId() == id)) {
                throw new IllegalStateException("Dữ liệu đang được sử dụng, không thể xóa");
            }
            return shop.getCustomers().remove(item);
        });
    }
}
