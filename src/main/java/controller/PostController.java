package com.novafeed.backend.controller;

import com.novafeed.backend.model.Post;
import com.novafeed.backend.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts") // Base URL for all endpoints
public class PostController {

    @Autowired
    private PostService postService;

    // Handles GET /api/posts
    @GetMapping 
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }

    // Handles GET /api/posts/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        return postService.getPostById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Handles POST /api/posts
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postService.createPost(post);
    }
}