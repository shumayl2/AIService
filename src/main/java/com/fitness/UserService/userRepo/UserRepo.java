package com.fitness.UserService.userRepo;

import com.fitness.UserService.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity,String> {

    Boolean existsByEmail(String email);
}
