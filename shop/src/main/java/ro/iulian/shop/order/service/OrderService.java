package ro.iulian.shop.order.service;

import ro.iulian.shop.order.domain.Order;

import java.util.List;

public interface OrderService {

    List<Order> findAll();

    Order findById(Long id);
}
