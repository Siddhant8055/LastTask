package com.example.blog.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.blog.model.Comment;
import com.example.blog.model.Post;
import com.example.blog.repository.CommentRepository;
import com.example.blog.repository.PostRepository;
import com.example.blog.service.UserService;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final UserService userService;

    public ApiController(PostRepository postRepository, CommentRepository commentRepository, UserService userService) {
        this.postRepository = postRepository; this.commentRepository = commentRepository; this.userService = userService;
    }

    @GetMapping("/posts")
    public List<Post> listPosts() { return postRepository.findAll(); }

    @GetMapping("/posts/{id}")
    public ResponseEntity<Post> getPost(@PathVariable Long id) {
        return postRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/posts")
    public ResponseEntity<Post> createPost(@RequestBody Post post, Principal principal) {
        post.setId(null);
        post.setAuthor(principal != null ? principal.getName() : "Anonymous");
        post.setCreatedAt(java.time.LocalDateTime.now());
        Post saved = postRepository.save(post);
        return ResponseEntity.ok(saved);
    }

    @org.springframework.web.bind.annotation.PutMapping("/posts/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Long id, @RequestBody Post postForm, Principal principal) {
        return postRepository.findById(id).map(post -> {
            post.setTitle(postForm.getTitle());
            post.setContent(postForm.getContent());
            Post saved = postRepository.save(post);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/posts/{id}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable Long id, @RequestBody Comment comment, Principal principal) {
        return postRepository.findById(id).map(p -> {
            comment.setPost(p);
            comment.setAuthor(principal != null ? principal.getName() : "Anonymous");
            Comment saved = commentRepository.save(comment);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestParam String username, @RequestParam String password) {
        userService.register(username, password);
        return ResponseEntity.ok("registered");
    }
}
