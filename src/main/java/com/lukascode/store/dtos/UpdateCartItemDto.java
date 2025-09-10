package com.lukascode.store.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateCartItemDto {

    @NotNull
    @Min(value = 1, message = "Min is 1")
    @Max(value = 100, message = "Max is 100")
    private Integer quantity;
}

