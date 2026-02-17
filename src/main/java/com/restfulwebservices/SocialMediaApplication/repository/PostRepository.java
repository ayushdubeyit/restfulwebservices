package com.restfulwebservices.SocialMediaApplication.repository;

import com.restfulwebservices.SocialMediaApplication.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  PostRepository extends JpaRepository<Post,Long> {
}
