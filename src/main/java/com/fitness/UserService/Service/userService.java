package com.fitness.UserService.Service;


import com.fitness.UserService.DTO.UserResponse;
import com.fitness.UserService.Entity.RequestRegister;
import com.fitness.UserService.Entity.UserEntity;
import com.fitness.UserService.Exception.ResourceNotFoundException;
import com.fitness.UserService.payload.ModelMapper;
import com.fitness.UserService.userRepo.UserRepo;
import org.apache.catalina.mapper.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class userService {



    @Autowired
    private UserRepo userRepo;



    public UserResponse addUser(RequestRegister user){
        ModelMapper mapper = Mappers.getMapper(ModelMapper.class);
        UserEntity userEntity = new UserEntity();
        UserEntity userEntity1 = mapper.mapRequestToUserEntity(user);
        String id = UUID.randomUUID().toString();
        userEntity1.setId(id);


        userRepo.save(userEntity1);


        if(userRepo.existsByEmail(userEntity1.getEmail())){
            throw new RuntimeException("Email already exists");
        }
        UserResponse userResponse = mapper.mapUserEntityToUserResponse(userEntity1);
        return userResponse;
    }


    public List<UserEntity> findAllUser (){
        return userRepo.findAll();
    }

    public UserResponse findById(String userId){
        ModelMapper mapper = Mappers.getMapper(ModelMapper.class);

        UserEntity userEntity = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with user id " + userId));

        UserResponse userResponse = mapper.mapUserEntityToUserResponse(userEntity);


        return userResponse;


    }

    public Boolean validateUser(String userid){
        return userRepo.existsById(userid);
    }
}
