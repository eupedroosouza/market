package io.github.eupedroosouza.market.component;

import io.github.eupedroosouza.market.dto.CreateAdminUserDTO;
import io.github.eupedroosouza.market.model.role.Role;
import io.github.eupedroosouza.market.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class FirstStartCreateAdminComponent implements ApplicationRunner {

    private static final Logger LOG = LoggerFactory.getLogger(FirstStartCreateAdminComponent.class);

    private final AdminService adminService;

    @Override
    public void run(ApplicationArguments args) {
        if (adminService.count() == 0) {
            adminService.createUser(new CreateAdminUserDTO("admin", "admin@email.com", "admin", Set.of(Role.ADMIN, Role.MANAGER)));
            LOG.info("Created user 'admin' with password 'admin' by default. Please, login and create another manager admin account and delete this account.");
        }
    }
}
