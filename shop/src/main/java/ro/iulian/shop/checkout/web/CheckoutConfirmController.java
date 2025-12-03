package ro.iulian.shop.checkout.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CheckoutConfirmController {

    @GetMapping("/checkout/confirm")
    public String showConfirmation(Model model) {
        model.addAttribute("pageTitle", "Comandă trimisă");
        return "checkout/confirm";
    }

    @GetMapping("/checkout/error")
    public String showError(Model model) {
        model.addAttribute("pageTitle", "Eroare comandă");
        return "checkout/error";
    }
}
