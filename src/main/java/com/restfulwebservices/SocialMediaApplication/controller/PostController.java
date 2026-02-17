package com.restfulwebservices.SocialMediaApplication.controller;


import com.restfulwebservices.SocialMediaApplication.entity.Post;
import com.restfulwebservices.SocialMediaApplication.entity.User;
import com.restfulwebservices.SocialMediaApplication.repository.PostRepository;
import com.restfulwebservices.SocialMediaApplication.repository.UserRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/{userid}/posts")
@RequiredArgsConstructor
public class PostController {



    private final UserRepository userRepository;
    private final PostRepository postRepository;


    @PostMapping
    public Post createPost(@PathVariable Long userid , @RequestBody Post post){
        User user = userRepository.findById(userid)
                .orElseThrow(()-> new IllegalArgumentException("User Not Found"));
        post.setUser(user);

        return postRepository.save(post);
    }
    @GetMapping
    public List<Post> getPosts(@PathVariable Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getPosts();
    }
    @DeleteMapping("/{postId}")
    public String deletePost(@PathVariable Long postId) {
        postRepository.deleteById(postId);
        return "Post deleted successfully";
    }
}
