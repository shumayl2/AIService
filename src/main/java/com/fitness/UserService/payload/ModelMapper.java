package com.fitness.UserService.payload;


import com.fitness.UserService.DTO.UserResponse;
import com.fitness.UserService.Entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface ModelMapper {
    @Mapping(source = "firstname" , target = "pehlatname")
    UserResponse mapUserEntityToUserResponse(UserEntity user);
}
