package com.lukascode.store.mappers;

import com.lukascode.store.dtos.CartDto;
import com.lukascode.store.dtos.CartItemDto;
import com.lukascode.store.entities.Cart;
import com.lukascode.store.entities.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {

    @Mapping(target = "items", source = "items")
    @Mapping(target = "totalPrice", expression = "java(cart.getTotalPrice())")
    public CartDto toDto(Cart cart);

    @Mapping(target = "totalPrice", expression ="java(cartItem.getTotalPrice())" )
    @Mapping(target = "cartProductDto", source = "product")
    public CartItemDto toDto(CartItem cartItem);
}
