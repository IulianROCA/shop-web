package ro.iulian.shop.legal.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PrivacyController {

    @GetMapping("/privacy")
    public String privacy(Model model) {
        model.addAttribute("pageTitle", "Politică de Confidențialitate");
        model.addAttribute("heading", "Politică de Confidențialitate");
        model.addAttribute("introText",
                "Aceasta este versiunea inițială a paginii Politică de Confidențialitate. Conținutul final va fi adăugat în etapa legală.");
        return "legal/privacy";  // 🔴 schimbat
    }
}
