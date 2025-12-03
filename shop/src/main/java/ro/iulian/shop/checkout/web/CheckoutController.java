package ro.iulian.shop.checkout.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CheckoutController {

    @GetMapping("/checkout")
    public String showCheckout(Model model) {
        model.addAttribute("pageTitle", "Finalizare comandă");
        return "checkout/checkout";   // ← actualizat
    }
}
