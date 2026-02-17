package com.restfulwebservices.SocialMediaApplication.repository;

import com.restfulwebservices.SocialMediaApplication.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
