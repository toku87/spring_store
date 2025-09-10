package com.lukascode.store.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data

public class CartProductDto {

    private Long id;
    private String name;
    private BigDecimal price;
}
