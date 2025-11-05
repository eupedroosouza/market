package io.github.eupedroosouza.market.model.admin;

import io.github.eupedroosouza.market.model.role.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.CredentialsContainer;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.rememberme.PersistentRememberMeToken;

import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "admins")
public class Admin implements UserDetails, CredentialsContainer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String username;
    private String email;
    private String password;
    @ElementCollection(targetClass = Role.class, fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "admins_authorities")
    @Column(name = "authority")
    private Set<Role> authorities;

    @Override
    public void eraseCredentials() {
        this.password = null;
    }

    public boolean isManager() {
        return authorities.contains(Role.MANAGER);
    }

}
