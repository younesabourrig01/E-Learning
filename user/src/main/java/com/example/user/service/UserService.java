package com.example.user.service;

import com.example.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    final UserRepository repo;
    public UserService(UserRepository repo){
        this.repo = repo;
    }

    //get all ens
    //get all admins
    //get all students
    //create user
    //update user
    //delete user
}
