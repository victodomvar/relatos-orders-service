package com.relatosdepapel.ordersservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        Long bookId,
        String customerEmail,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice,
        String status,
        LocalDateTime createdAt
) {
}
