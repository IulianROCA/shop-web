package ro.iulian.shop.admin.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ro.iulian.shop.core.exception.ResourceNotFoundException;
import ro.iulian.shop.order.domain.Order;
import ro.iulian.shop.order.service.OrderService;

@Controller
public class AdminOrdersController {

    private final OrderService orderService;

    public AdminOrdersController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/admin/orders")
    public String showAdminOrders(Model model) {
        model.addAttribute("pageTitle", "Admin – Comenzi");
        model.addAttribute("orders", orderService.findAll());
        return "admin/orders";
    }

    @GetMapping("/admin/orders/{id}")
    public String showAdminOrderDetails(@PathVariable("id") Long id, Model model) {
        Order order = orderService.findById(id);
        if (order == null) {
            throw new ResourceNotFoundException("Comanda nu a fost găsită pentru id: " + id);
        }

        model.addAttribute("pageTitle", "Admin – Detalii comandă " + order.getOrderNumber());
        model.addAttribute("order", order);
        return "admin/order-details";
    }
}
