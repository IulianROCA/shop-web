package ro.iulian.shop.admin.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminProductsController {

    @GetMapping("/admin/products")
    public String showAdminProducts(Model model) {
        model.addAttribute("pageTitle", "Admin – Produse");
        return "admin/products";
    }
}
