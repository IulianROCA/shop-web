package ro.iulian.shop.legal.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TermsController {

    @GetMapping("/terms")
    public String terms(Model model) {
        model.addAttribute("pageTitle", "Termeni și Condiții");
        model.addAttribute("heading", "Termeni și Condiții");
        model.addAttribute("introText",
                "Aceasta este versiunea inițială a paginii Termeni și Condiții. Conținutul final va fi adăugat în etapa legală.");
        return "legal/terms";  // 🔴 AICI am schimbat
    }
}
