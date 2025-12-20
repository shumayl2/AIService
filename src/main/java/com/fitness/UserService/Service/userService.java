package com.fitness.UserService.Service;


import com.fitness.UserService.DTO.UserResponse;
import com.fitness.UserService.Entity.UserEntity;
import com.fitness.UserService.Exception.ResourceNotFoundException;
import com.fitness.UserService.payload.ModelMapper;
import com.fitness.UserService.userRepo.UserRepo;
import org.apache.catalina.mapper.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService {



    @Autowired
    private UserRepo userRepo;

    public UserEntity addUser(UserEntity user){
        if(userRepo.findById(user.getId()).isPresent()){
            System.out.println("User Already exists");
        }
        return  userRepo.save(user);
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
}
