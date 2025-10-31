package io.github.eupedroosouza.market.controller.dashboard.product;

import io.github.eupedroosouza.market.dto.CreateProductDTO;
import io.github.eupedroosouza.market.form.ProductForm;
import io.github.eupedroosouza.market.model.Product;
import io.github.eupedroosouza.market.service.ProductService;
import io.github.eupedroosouza.market.service.UploadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.HashMap;
import java.util.Optional;

@Controller
@RequestMapping("dashboard/product/")
@RequiredArgsConstructor
public class DashboardProductController {

    private final ProductService productService;
    private final UploadService uploadService;

    @GetMapping("list")
    public String listProducts(Model model, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int pageSize) {
        Page<Product> productPage = productService.getPagedProducts(page < 0 ? 0 : page, pageSize);
        model.addAttribute("page", productPage);
        model.addAttribute("pageSize", pageSize);
        return "dashboard/product/list";
    }

    @GetMapping("new/")
    public String newProductGet(Model model) {
        return "dashboard/product/new";
    }

    @PostMapping("new/")
    public String newProductPost(Model model,
                                 @Valid @ModelAttribute ProductForm form,
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes,
                                 @RequestParam HashMap<String, String> allParams) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("form", allParams);
            redirectAttributes.addFlashAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return "redirect:/dashboard/product/new/";
        }

        if (form.getImage().isEmpty()) {
            redirectAttributes.addFlashAttribute("form", allParams);
            redirectAttributes.addFlashAttribute("error", "A imagem é obrigatória.");
            return "redirect:/dashboard/product/new/";
        }

        String image;
        try {
            image = uploadService.saveImage(form.getImage());
        } catch (Exception e) {
            e.printStackTrace(System.err);
            redirectAttributes.addFlashAttribute("form", allParams);
            redirectAttributes.addFlashAttribute("error", "Erro interno do servidor.");
            return "redirect:/dashboard/product/new/";
        }

        CreateProductDTO createProductDTO = new CreateProductDTO(form.getName(), form.getDescription(), image, form.getPrice());
        Product product = productService.createProduct(createProductDTO);
        redirectAttributes.addFlashAttribute("success", "Produto #" + product.getId() + " criado com sucesso");
        return String.format("redirect:/dashboard/product/edit/%d", product.getId());
    }

    @GetMapping("edit/{id}")
    public String editProductGet(Model model, @PathVariable long id) {

        Optional<Product> productOptional = productService.getProduct(id);
        if (productOptional.isEmpty()) {
            return "redirect:/dashboard/product/list";
        }
        model.addAttribute("product", productOptional.orElseThrow());

        return "dashboard/product/edit";
    }

    @PostMapping("edit/{id}")
    public String editProductPost(Model model,
                                  @PathVariable long id,
                                  @Valid @ModelAttribute ProductForm form,
                                  BindingResult result,
                                  RedirectAttributes redirectAttributes) {
        Optional<Product> productOptional = productService.getProduct(id);
        if (productOptional.isEmpty()) {
            return "redirect:/dashboard/product/list";
        }
        Product product = productOptional.orElseThrow();

        String redirect = String.format("redirect:/dashboard/product/edit/%d", product.getId());
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return redirect;
        }

        product.setName(form.getName());
        product.setDescription(form.getDescription());
        product.setPrice(form.getPrice());
        product.setEnabled(form.isEnabled());
        if (!form.getImage().isEmpty()) {
            try {
                product.setImage(uploadService.saveImage(form.getImage()));
            } catch (IOException e) {
                redirectAttributes.addFlashAttribute("error", "Erro interno do servidor");
                return redirect;
            }
        }

        productService.saveProduct(product);

        redirectAttributes.addFlashAttribute("success", "Alterações feitas com sucesso.");
        return redirect;
    }

    @GetMapping("delete/{id}")
    public String deleteProduct(@PathVariable long id, RedirectAttributes redirectAttributes) {
        Optional<Product> productOptional = productService.getProduct(id);

        if (productOptional.isEmpty()) {
            return "redirect:/dashboard/product/list";
        }
        Product product = productOptional.orElseThrow();
        productService.deleteProduct(product);
        redirectAttributes.addFlashAttribute("success", "Produto \"" + product.getName() + "\" (#" + product.getId() + ") foi excluído com sucesso.");
        return "redirect:/dashboard/product/list";
    }

}
