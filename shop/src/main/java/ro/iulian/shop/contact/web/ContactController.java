package ro.iulian.shop.contact.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ContactController {

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("pageTitle", "Contact");
        model.addAttribute("heading", "Contact");
        model.addAttribute("introText",
                "Dacă ai întrebări legate de produsele realizate cu laserul sau vrei o ofertă personalizată, mă poți contacta folosind formularul de mai jos.");
        return "contact";
    }
}
