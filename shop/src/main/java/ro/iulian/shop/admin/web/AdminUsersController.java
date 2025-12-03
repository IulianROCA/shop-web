package ro.iulian.shop.admin.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminUsersController {

    @GetMapping("/admin/users")
    public String showAdminUsers(Model model) {
        model.addAttribute("pageTitle", "Admin – Utilizatori");
        return "admin/users";
    }
}
