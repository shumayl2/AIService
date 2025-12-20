package com.fitness.UserService.Controller;


import com.fitness.UserService.DTO.UserResponse;
import com.fitness.UserService.Entity.UserEntity;
import com.fitness.UserService.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {


    @Autowired
    private userService userService;

    @PostMapping()
    public ResponseEntity<UserEntity> addUser(@RequestBody UserEntity userEntity){
        UserEntity userEntity1 = userService.addUser(userEntity);

        return new ResponseEntity<>(userEntity1, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<UserEntity>> getUser(){
        List<UserEntity> allUser = userService.findAllUser();

        return new ResponseEntity<>(allUser,HttpStatus.OK);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getById(@PathVariable String userId){
        UserResponse byId = userService.findById(userId);
        return new ResponseEntity<>(byId,HttpStatus.OK);
    }
}
