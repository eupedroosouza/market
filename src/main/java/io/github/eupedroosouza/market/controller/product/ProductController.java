package io.github.eupedroosouza.market.controller.product;

import io.github.eupedroosouza.market.model.Product;
import io.github.eupedroosouza.market.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Controller
@RequestMapping("product/")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("{id}")
    public String productGet(Model model, @PathVariable long id) {
        Optional<Product> productOptional = productService.getProduct(id);
        if (productOptional.isEmpty()) {
            return "redirect:/product/list";
        }
        Product product = productOptional.orElseThrow();
        model.addAttribute("product", product);
        return "product/product";
    }

    @GetMapping("list")
    public String productList(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Product> productPage = productService.getPagedProducts(page < 0 ? 0 : page, 12);
        model.addAttribute("page", productPage);
        return "product/list";
    }
}
