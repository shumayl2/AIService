package com.fitness.UserService.payload;


import com.fitness.UserService.DTO.UserResponse;
import com.fitness.UserService.Entity.RequestRegister;
import com.fitness.UserService.Entity.UserEntity;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface ModelMapper {
//    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "firstname" , target = "pehlatname")
    @Mapping(source = "lastname", target = "akhriname")
   // @Mapping(source = "lastname", target = "akhriname", defaultValue = "Islam")
    UserResponse mapUserEntityToUserResponse(UserEntity user);

    UserEntity mapRequestToUserEntity(RequestRegister user);
}
