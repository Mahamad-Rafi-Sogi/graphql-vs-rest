package com.example.demo.dto;

import java.util.List;

public class UserWithPostsDTO {
    private String name;
    private List<PostDTO> posts;

    public UserWithPostsDTO(String name, List<PostDTO> posts) {
        this.name = name;
        this.posts = posts;
    }

    // Getters
}
