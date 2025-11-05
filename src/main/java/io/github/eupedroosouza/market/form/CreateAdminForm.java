package io.github.eupedroosouza.market.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
public class CreateAdminForm {

    @NotNull(message = "Usuário é obrigatório.")
    @NotBlank(message = "Usuário é obrigatório.")
    private String username;

    @NotNull(message = "E-mail é obrigatório.")
    @NotBlank(message = "E-mail é obrigatório.")
    @Email(message = "E-mail inválido.")
    private String email;

    private boolean manager;


}
