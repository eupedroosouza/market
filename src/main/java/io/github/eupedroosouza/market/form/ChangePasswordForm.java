package io.github.eupedroosouza.market.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangePasswordForm {

    @NotNull(message = "Senha atual é obrigatória.")
    @NotBlank(message = "Senha atual é obrigatória.")
    private String actualPassword;

    @NotNull(message = "Senha é obrigatório.")
    @NotBlank(message = "Senha é obrigatório.")
    @Size(min = 6, max = 64, message = "Sua senha deve ter de 6 a 64 caracteres.")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[ -/:-@\\[-`{-~]).{6,64}$", message = "A sua senha deve ter um número, símbolo (!, @, #, $, %, &, *) e letras maiúsculas e minúsculas.")
    private String password;

    @NotNull(message = "Confirmar-senha é obrigatório.")
    @NotBlank(message = "Confirmar-senha é obrigatório.")
    private String confirmPassword;

}
