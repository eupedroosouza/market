package io.github.eupedroosouza.market.dto;

import io.github.eupedroosouza.market.model.role.Role;

import java.util.Set;

public record CreateAdminUserDTO(String username, String email, String password, Set<Role> authorities) {
}
