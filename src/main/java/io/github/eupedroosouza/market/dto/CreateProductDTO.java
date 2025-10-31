package io.github.eupedroosouza.market.dto;

import java.math.BigDecimal;

public record CreateProductDTO(String name, String description, String image, BigDecimal price) {
}
