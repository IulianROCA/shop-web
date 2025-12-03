package ro.iulian.shop.admin.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminDashboardController {

    @GetMapping("/admin")
    public String showAdminDashboard(Model model) {
        model.addAttribute("pageTitle", "Panou administrare");
        return "admin/dashboard";
    }
}
