package com.restfulwebservices.SocialMediaApplication.service;


import com.restfulwebservices.SocialMediaApplication.entity.User;
import com.restfulwebservices.SocialMediaApplication.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public List<User> getAllUser(){
        return  userRepo.findAll();
    }

    public User findById(Long id){
        return userRepo.findById(id)
                .orElseThrow(()->
                        new IllegalArgumentException("NO DATA FOUND ASSOCIATED WITH THIS ID"));
    }

    public User createUser(User user){
        return userRepo.save(user);
    }
    public void deleteUser(Long id){
        userRepo.deleteById(id);
    }


}
