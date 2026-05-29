package com.relatosdepapel.ordersservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotNull Long bookId,
        @Email @NotNull String customerEmail,
        @Min(1) @NotNull Integer quantity
) {
}
