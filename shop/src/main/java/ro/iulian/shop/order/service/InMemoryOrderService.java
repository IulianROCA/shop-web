package ro.iulian.shop.order.service;

import org.springframework.stereotype.Service;
import ro.iulian.shop.order.domain.Order;
import ro.iulian.shop.order.domain.OrderItem;
import ro.iulian.shop.order.domain.OrderStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class InMemoryOrderService implements OrderService {

    private final List<Order> orders = new ArrayList<>();

    public InMemoryOrderService() {
        this.orders.addAll(createDemoOrders());
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders);
    }

    @Override
    public Order findById(Long id) {
        if (id == null) {
            return null;
        }
        return orders.stream()
                .filter(order -> id.equals(order.getId()))
                .findFirst()
                .orElse(null);
    }

    private List<Order> createDemoOrders() {
        Order order1 = new Order(
                1L,
                "#10001",
                "demo-user",
                "01.12.2025",
                OrderStatus.DELIVERED,
                new BigDecimal("212"),
                Arrays.asList(
                        new OrderItem("Organizator tacâmuri MDF", 1, new BigDecimal("120")),
                        new OrderItem("Set etichete autocolant", 2, new BigDecimal("46"))
                )
        );

        Order order2 = new Order(
                2L,
                "#10002",
                "demo-user2",
                "03.12.2025",
                OrderStatus.PROCESSING,
                new BigDecimal("145"),
                Arrays.asList(
                        new OrderItem("Puzzle tangram lemn", 1, new BigDecimal("80")),
                        new OrderItem("Cutie personalizată", 1, new BigDecimal("65"))
                )
        );

        Order order3 = new Order(
                3L,
                "#10003",
                "demo-user3",
                "05.12.2025",
                OrderStatus.CANCELLED,
                new BigDecimal("89"),
                Arrays.asList(
                        new OrderItem("Tablou gravat laser A4", 1, new BigDecimal("89"))
                )
        );

        return Arrays.asList(order1, order2, order3);
    }
}
