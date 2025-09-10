package com.lukascode.store.mappers;

import com.lukascode.store.dtos.OrderDto;
import com.lukascode.store.entities.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderDto toDto(Order order);
}
