package com.lukascode.store.mappers;

import com.lukascode.store.dtos.RegisterUserDto;
import com.lukascode.store.dtos.UpdateUserDto;
import com.lukascode.store.dtos.UserDto;
import com.lukascode.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDto toDto(User user);

    User toEntity(RegisterUserDto registerUserDto);

    void update(UpdateUserDto updateUserDto, @MappingTarget User user);
}
