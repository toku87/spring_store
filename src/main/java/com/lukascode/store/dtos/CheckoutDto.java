package com.lukascode.store.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CheckoutDto {
    @NotNull(message = "Cart ID is required")
    private UUID cartId;
}
