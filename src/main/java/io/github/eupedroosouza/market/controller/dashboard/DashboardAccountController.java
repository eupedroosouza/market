package io.github.eupedroosouza.market.controller.dashboard;

import io.github.eupedroosouza.market.form.ChangeEmailForm;
import io.github.eupedroosouza.market.form.ChangePasswordForm;
import io.github.eupedroosouza.market.model.admin.Admin;
import io.github.eupedroosouza.market.service.AdminService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Slf4j
@Controller
@RequestMapping("/dashboard/account")
@RequiredArgsConstructor
public class DashboardAccountController {

    private final AdminService adminService;

    @GetMapping
    public String account(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return "redirect:/dashboard/login";
        }

        Optional<Admin> adminOptional = adminService.findByUsername(authentication.getName());
        if (adminOptional.isEmpty()) {
            return "redirect:/dashboard/login";
        }
        Admin admin = adminOptional.orElseThrow();
        model.addAttribute("admin", admin);

        return "dashboard/account/account";
    }

    @GetMapping("/changepass")
    public String changePassGet() {
        return "dashboard/account/changepass";
    }

    @PostMapping("/changepass")
    public String changePass(HttpServletRequest request,
                             @Valid @ModelAttribute ChangePasswordForm form,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {

        String redirect = "redirect:/dashboard/account/changepass";
        String loginRedirect = "redirect:/dashboard/login";

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return redirect;
        }

        if (!form.getPassword().equals(form.getConfirmPassword())) {
            redirectAttributes.addFlashAttribute("error", "As senhas não são iguais.");
            return redirect;
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return loginRedirect;
        }
        Optional<Admin> adminOptional = adminService.findByUsername(authentication.getName());
        if (adminOptional.isEmpty()) {
            return loginRedirect;
        }
        Admin admin = adminOptional.orElseThrow();
        if (!adminService.matchesPassword(form.getActualPassword(), admin.getPassword())) {
            redirectAttributes.addFlashAttribute("error", "A senha atual está incorreta.");
            return redirect;
        }
        admin.eraseCredentials();

        admin.setPassword(adminService.encodePassword(form.getPassword()));
        adminService.save(admin);

        adminService.invalidateSessions(admin.getUsername());

        redirectAttributes.addFlashAttribute("success", "Senha alterada com sucesso.");

        return loginRedirect;
    }

    @GetMapping("/changeemail")
    public String changeEmailGet(Model model) {
        String loginRedirect = "redirect:/dashboard/login";
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return loginRedirect;
        }
        Optional<Admin> adminOptional = adminService.findByUsername(authentication.getName());
        if (adminOptional.isEmpty()) {
            return loginRedirect;
        }
        Admin admin = adminOptional.orElseThrow();
        model.addAttribute("admin", admin);
        return "/dashboard/account/changeemail";
    }

    @PostMapping("/changeemail")
    public String changeEmail(@Valid @ModelAttribute ChangeEmailForm form, BindingResult result, RedirectAttributes redirectAttributes) {
        String redirect = "redirect:/dashboard/account/changeemail";
        String loginRedirect = "redirect:/dashboard/login";

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", result.getAllErrors().get(0).getDefaultMessage());
            return redirect;
        }

        if (!form.getEmail().equals(form.getConfirmEmail())) {
            redirectAttributes.addFlashAttribute("error", "Os e-mails não são iguais.");
            return redirect;
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return loginRedirect;
        }
        Optional<Admin> adminOptional = adminService.findByUsername(authentication.getName());
        if (adminOptional.isEmpty()) {
            return loginRedirect;
        }
        Admin admin = adminOptional.orElseThrow();
        if (admin.getEmail().equals(form.getEmail())) {
            redirectAttributes.addFlashAttribute("error", "O seu atual e-mail já é: \"" + form.getEmail() + "\".");
            return redirect;
        }

        admin.setEmail(form.getEmail());
        adminService.save(admin);
        redirectAttributes.addFlashAttribute("success", "E-mail trocado com sucesso para \"" + form.getEmail() + "\".");

        return redirect;
    }


}
