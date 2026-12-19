package org.example.springaiagentdemo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderDTO(
        String orderId,
        String productId,
        String productName,
        Integer quantity,
        BigDecimal amount,
        String status,
        LocalDateTime purchaseTime
) {
}