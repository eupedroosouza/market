package io.github.eupedroosouza.market.component;

import io.github.eupedroosouza.market.service.AdminService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class DashboardAdminExistenceFilter extends OncePerRequestFilter {

    private final AdminService adminService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (request.getRequestURI().startsWith("/dashboard/")) {
            if (authentication != null && authentication.isAuthenticated()) {
                String username = authentication.getName();

                if (adminService.findByUsername(username).isEmpty()) {
                    request.getSession().invalidate();
                    SecurityContextHolder.clearContext();
                    response.sendRedirect("/dashboard/login?logout");
                    return;
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}
