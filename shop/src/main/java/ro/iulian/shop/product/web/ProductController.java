package ro.iulian.shop.product.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ro.iulian.shop.product.domain.Product;

import java.util.List;

@Controller
public class ProductController {

    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("pageTitle", "Produse");
        model.addAttribute("heading", "Lista de produse");
        model.addAttribute(
                "introText",
                "Aici va apărea lista de produse tăiate / gravate cu laser. Deocamdată este doar o pagină de test."
        );

        List<Product> products = List.of(
                new Product(
                        1L,
                        "Organizator tacâmuri din lemn",
                        "Organizator pentru sertar, realizat din lemn, decupat cu laser.",
                        150
                ),
                new Product(
                        2L,
                        "Puzzle tangram din lemn",
                        "Set puzzle tangram cu 7 piese, ideal pentru copii și adulți.",
                        80
                ),
                new Product(
                        3L,
                        "Placă decor gravată",
                        "Placă decorativă din lemn cu gravură personalizată.",
                        120
                )
        );

        model.addAttribute("products", products);

        return "products";
    }
}
