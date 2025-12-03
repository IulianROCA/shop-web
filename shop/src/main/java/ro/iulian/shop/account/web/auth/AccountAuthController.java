package ro.iulian.shop.account.web.auth;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccountAuthController {

    @GetMapping("/account/login")
    public String showLoginPage() {
        return "account/login";
    }

    @GetMapping("/account/register")
    public String showRegistrationPage() {
        return "account/register";
    }

    @GetMapping("/account/logout")
    public String showLogoutPage() {
        // În viitor aici putem pune logica de logout real
        return "account/logout";
    }
}
