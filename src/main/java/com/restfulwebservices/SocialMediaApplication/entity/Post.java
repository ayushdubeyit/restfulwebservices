package com.restfulwebservices.SocialMediaApplication.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    //many post can be mapped to single user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
