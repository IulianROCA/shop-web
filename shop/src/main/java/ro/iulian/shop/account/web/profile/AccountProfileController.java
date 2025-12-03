package ro.iulian.shop.account.web.profile;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccountProfileController {

    @GetMapping("/account/profile")
    public String showProfilePage() {
        return "account/profile";
    }

    @GetMapping("/account/addresses")
    public String showAddressesPage() {
        return "account/addresses";
    }

    @GetMapping("/account/payments")
    public String showPaymentMethodsPage() {
        return "account/payments";
    }

    @GetMapping("/account/settings")
    public String showSettingsPage() {
        return "account/settings";
    }
}
