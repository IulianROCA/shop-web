package ro.iulian.shop.account.web.orders;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ro.iulian.shop.order.service.OrderService;

@Controller
public class AccountOrdersController {

    private final OrderService orderService;

    public AccountOrdersController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/account/orders")
    public String showUserOrders(Model model) {
        // În viitor: filtrăm comenzile după utilizatorul logat.
        // Momentan: afișăm toate comenzile demo.
        model.addAttribute("pageTitle", "Comenzile mele");
        model.addAttribute("orders", orderService.findAll());
        return "account/orders";
    }
}
