package io.github.eupedroosouza.market.controller.dashboard;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard/login")
@RequiredArgsConstructor
public class DashboardLoginController {

    @GetMapping
    public String loginPage(Model model) {
        return "dashboard/login/login";
    }

}
