package io.github.eupedroosouza.market.service;

import io.github.eupedroosouza.market.dto.CreateAdminUserDTO;
import io.github.eupedroosouza.market.model.admin.Admin;
import io.github.eupedroosouza.market.repository.AdminRepository;
import io.github.eupedroosouza.market.util.PasswordGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminService implements UserDetailsService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final PasswordGenerator passwordGenerator = new PasswordGenerator(16);
    private final SessionRegistry sessionRegistry;

    private final HashMap<String, UserDetails> cache = new HashMap<>();

    public Admin createUser(CreateAdminUserDTO dto) {
        Admin admin = new Admin();
        admin.setUsername(dto.username());
        admin.setEmail(dto.email());
        admin.setPassword(passwordEncoder.encode(dto.password()));
        admin.setAuthorities(dto.authorities());
        return adminRepository.save(admin);
    }

    public void save(Admin admin) {
        adminRepository.save(admin);
    }

    public void delete(Admin admin) {
        adminRepository.delete(admin);
    }

    public Optional<Admin> findById(long id) {
        return adminRepository.findById(id);
    }

    public Optional<Admin> findByUsername(String username) {
        return adminRepository.findByUsername(username);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Username " + username + " not found"));
    }


    public Page<Admin> getPagedAdmins(int page, int pageSize) {
        Pageable pageable = page != -1 ? PageRequest.of(Math.max(page, 0), pageSize) : Pageable.unpaged();
        return adminRepository.findAll(pageable);
    }

    public long count() {
        return adminRepository.count();
    }

    public String generatePassword() {
        return passwordGenerator.generatePassword();
    }

    public boolean matchesPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    public String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

    public void invalidateSessions(String username) {
        sessionRegistry.getAllPrincipals().stream()
                .filter(o -> o instanceof UserDetails userDetails && userDetails.getUsername().equals(username))
                .forEach(o -> sessionRegistry.getAllSessions(o, true)
                        .forEach(SessionInformation::expireNow));
    }


}
