package io.github.eupedroosouza.market.configuration;

import io.github.eupedroosouza.market.component.DashboardAdminExistenceFilter;
import io.github.eupedroosouza.market.repository.AdminRepository;
import io.github.eupedroosouza.market.service.AdminService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.rememberme.*;

import javax.sql.DataSource;

@Order(1)
@Configuration
public class DashboardSecurityConfiguration {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, UserDetailsService userDetailsService, PersistentTokenRepository persistentTokenRepository, ApplicationConfiguration applicationConfiguration, DashboardAdminExistenceFilter dashboardAdminExistenceFilter, SessionRegistry sessionRegistry) throws Exception {
        http.securityMatcher("/dashboard/**")
                .addFilterBefore(dashboardAdminExistenceFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/js/dashboard/**", "/css/dashboard/**").hasRole("ADMIN")
                        .requestMatchers("/dashboard/admins/**").hasRole("MANAGER")
                        .requestMatchers("/dashboard", "/dashboard/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/upload/image").hasRole("ADMIN")
                        .requestMatchers("/dashboard/login", "/dashboard/logout").permitAll()
                        .anyRequest().permitAll())
                .csrf(configurer -> configurer.disable())
                .formLogin(configurer ->
                        configurer.loginPage("/dashboard/login")
                                .loginProcessingUrl("/dashboard/login")
                                .defaultSuccessUrl("/dashboard", true)
                                .permitAll())
                .logout(configurer ->
                        configurer.logoutUrl("/dashboard/logout")
                                .logoutSuccessUrl("/dashboard/login?logout")
                                .permitAll())
                .rememberMe(configurer ->
                        configurer.rememberMeParameter("remember-me")
                                .tokenRepository(persistentTokenRepository)
                                .key(applicationConfiguration.getRememberMeKey())
                                .userDetailsService(userDetailsService)
                                .tokenValiditySeconds(86400 * 3)) // 3 days
                .sessionManagement(configurer ->
                        configurer.maximumSessions(10)
                                .sessionRegistry(sessionRegistry)
                );
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);

        ProviderManager providerManager = new ProviderManager(daoAuthenticationProvider);
        providerManager.setEraseCredentialsAfterAuthentication(true);

        return providerManager;
    }

    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }

    @Bean
    public UserDetailsService userDetailsService(AdminRepository repository, PasswordEncoder passwordEncoder, SessionRegistry sessionRegistry) {
        return new AdminService(repository, passwordEncoder, sessionRegistry);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public PersistentTokenRepository tokenRepository(DataSource dataSource) {
        JdbcTokenRepositoryImpl repository = new JdbcTokenRepositoryImpl();
        repository.setDataSource(dataSource);
        return repository;
    }

}
