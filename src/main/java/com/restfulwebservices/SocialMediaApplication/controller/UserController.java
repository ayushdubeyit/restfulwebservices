package com.restfulwebservices.SocialMediaApplication.controller;


import com.restfulwebservices.SocialMediaApplication.entity.User;
import com.restfulwebservices.SocialMediaApplication.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

  private final UserService userService;

  @GetMapping("/users")
  public List<User> getAllUsers(){
      return userService.getAllUser();
  }

  @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id){
      return userService.findById(id);
  }
  @PostMapping("/users")
    public User addUser(@RequestBody User user){
      return userService.createUser(user);
  }
  @DeleteMapping("/users/{id}")
    public String removeUser(@PathVariable Long id){
      userService.deleteUser(id);
      return "User deleted Successfully";
  }

}
