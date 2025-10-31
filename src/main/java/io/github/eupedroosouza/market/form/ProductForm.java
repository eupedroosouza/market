package io.github.eupedroosouza.market.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductForm {

    @Size(max = 300, message = "Nome do produto não deve ultrapassar 300 caracteres.")
    @NotBlank(message = "Nome do produto é obrigatório.")
    private String name;

    @NotNull(message = "O preço é obrigatório.")
    @Positive(message = "Preço deve ser positivo.")
    private BigDecimal price;

    @NotNull(message = "A descrição é obrigatória.")
    private String description;

    private boolean enabled;

    @NotNull(message = "A imagem é obrigatória.")
    private MultipartFile image;

}
