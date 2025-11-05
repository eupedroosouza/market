package io.github.eupedroosouza.market.controller.dashboard;

import io.github.eupedroosouza.market.dto.CreateAdminUserDTO;
import io.github.eupedroosouza.market.form.CreateAdminForm;
import io.github.eupedroosouza.market.model.admin.Admin;
import io.github.eupedroosouza.market.model.role.Role;
import io.github.eupedroosouza.market.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Controller
@RequestMapping("/dashboard/admins")
@RequiredArgsConstructor
public class DashboardAdminsController {

    private final AdminService adminService;

    @GetMapping("/list")
    public String adminsList(Model model, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int pageSisze) {
        Page<Admin> adminPage = adminService.getPagedAdmins(page, pageSisze);
        model.addAttribute("page", adminPage);
        return "dashboard/admins/list";
    }

    @GetMapping("/new")
    public String adminsNewGet() {
        return "dashboard/admins/new";
    }

    @PostMapping("/new")
    public String adminsNew(@Valid @ModelAttribute CreateAdminForm form,
                            BindingResult result,
                            RedirectAttributes redirectAttributes) {

        String redirect = "redirect:/dashboard/admins/new";

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return redirect;
        }

        if (adminService.findByUsername(form.getUsername()).isPresent()) {
            redirectAttributes.addFlashAttribute("error", String.format("Já existe o usuário \"%s\".", form.getUsername()));
            return redirect;
        }

        Set<Role> authorities = new HashSet<>();
        authorities.add(Role.ADMIN);
        if (form.isManager()) {
            authorities.add(Role.MANAGER);
        }

        String password = adminService.generatePassword();
        CreateAdminUserDTO dto = new CreateAdminUserDTO(form.getUsername(), form.getEmail(), password, authorities);
        Admin admin = adminService.createUser(dto);
        redirectAttributes.addFlashAttribute("success", String.format("Usuário \"%s\" senha \"%s\" foi criado com sucesso", admin.getUsername(), password));
        admin.eraseCredentials();
        return "redirect:/dashboard/admins/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable long id, RedirectAttributes redirectAttributes) {

        String redirect = "redirect:/dashboard/admins/list";

        Optional<Admin> adminOptional = adminService.findById(id);
        if (adminOptional.isEmpty()) {
            return redirect;
        }
        Admin admin = adminOptional.get();

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (admin.getUsername().equals(authentication.getName())) {
            redirectAttributes.addFlashAttribute("error", "Você não pode excluir a si mesmo.");
            return redirect;
        }

        adminService.delete(admin);
        adminService.invalidateSessions(admin.getUsername());

        redirectAttributes.addFlashAttribute("success", String.format("Usuário \"%s\" excluído com sucesso.", admin.getUsername()));
        return redirect;
    }

}
