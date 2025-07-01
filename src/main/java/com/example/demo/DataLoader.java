package com.example.demo;

import com.example.demo.model.Post;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) {
        User u1 = new User();
        u1.setName("John");
        u1.setEmail("john@example.com");

        Post p1 = new Post();
        p1.setTitle("First Post");
        p1.setUser(u1);

        Post p2 = new Post();
        p2.setTitle("Second Post");
        p2.setUser(u1);

        u1.setPosts(List.of(p1, p2));

        userRepository.save(u1);
    }
}
