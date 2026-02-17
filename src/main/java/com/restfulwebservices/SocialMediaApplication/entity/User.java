package com.restfulwebservices.SocialMediaApplication.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private LocalDateTime localDateTime;


    //One user can have multiple posts
    @OneToMany(mappedBy = "user" , cascade = CascadeType.ALL)
    private List<Post> posts;

}
