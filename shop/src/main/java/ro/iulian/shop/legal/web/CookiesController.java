package ro.iulian.shop.legal.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CookiesController {

    @GetMapping("/cookies")
    public String cookies(Model model) {
        model.addAttribute("pageTitle", "Politică de Cookies");
        model.addAttribute("heading", "Politică de Cookies");
        model.addAttribute("introText",
                "Aceasta este versiunea inițială a paginii Politică de Cookies. Conținutul final va fi adăugat în etapa legală.");
        return "legal/cookies";  // 🔴 schimbat
    }
}
