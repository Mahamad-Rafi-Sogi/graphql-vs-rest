package com.example.demo.controller;

import com.example.demo.dto.UserDTO;
import com.example.demo.dto.UserWithPostsDTO;
import com.example.demo.dto.PostDTO;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow();
        return new UserDTO(user.getName(), user.getEmail());
    }

    @GetMapping("/{id}/with-posts")
    public UserWithPostsDTO getUserWithPosts(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow();
        List<PostDTO> posts = user.getPosts().stream()
                .map(p -> new PostDTO(p.getTitle()))
                .toList();
        return new UserWithPostsDTO(user.getName(), posts);
    }
}