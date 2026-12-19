package org.example.springaiagentdemo.dto;



import java.math.BigDecimal;

public record ProductDTO(
        String productId,
        String productName,
        String model,
        BigDecimal price
) {
}
