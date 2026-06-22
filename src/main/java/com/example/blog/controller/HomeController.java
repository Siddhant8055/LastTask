package com.example.blog.controller;

import com.example.blog.model.Comment;
import com.example.blog.model.Post;
import com.example.blog.repository.CommentRepository;
import com.example.blog.repository.PostRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Optional;

@Controller
public class HomeController {
    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    public HomeController(PostRepository postRepository, CommentRepository commentRepository) {
        this.postRepository = postRepository; this.commentRepository = commentRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", postRepository.findAll());
        return "index";
    }

    @GetMapping("/posts/new")
    public String newPostForm(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";
        model.addAttribute("post", new Post());
        return "post_form";
    }

    @PostMapping("/posts")
    public String createPost(@ModelAttribute Post post, Principal principal) {
        if (principal == null) return "redirect:/login";
        post.setAuthor(principal.getName());
        postRepository.save(post);
        return "redirect:/";
    }

    @GetMapping("/posts/{id}")
    public String viewPost(@PathVariable Long id, Model model) {
        Optional<Post> p = postRepository.findById(id);
        if (p.isEmpty()) return "redirect:/";
        model.addAttribute("post", p.get());
        model.addAttribute("comment", new Comment());
        return "post";
    }

    @PostMapping("/posts/{id}/comments")
    public String addComment(@PathVariable Long id, @ModelAttribute Comment comment, Principal principal) {
        Optional<Post> p = postRepository.findById(id);
        if (p.isEmpty()) return "redirect:/";
        Post post = p.get();
        comment.setAuthor(principal != null ? principal.getName() : "Anonymous");
        comment.setPost(post);
        commentRepository.save(comment);
        return "redirect:/posts/" + id;
    }

    @GetMapping("/posts/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, Principal principal) {
        Optional<Post> p = postRepository.findById(id);
        if (p.isEmpty()) return "redirect:/";
        Post post = p.get();
        if (!post.getAuthor().equals(principal != null ? principal.getName() : "")) return "redirect:/";
        model.addAttribute("post", post);
        return "post_form";
    }

    @PostMapping("/posts/{id}/update")
    public String updatePost(@PathVariable Long id, @ModelAttribute Post form, Principal principal) {
        Optional<Post> p = postRepository.findById(id);
        if (p.isEmpty()) return "redirect:/";
        Post post = p.get();
        if (!post.getAuthor().equals(principal != null ? principal.getName() : "")) return "redirect:/";
        post.setTitle(form.getTitle()); post.setContent(form.getContent());
        postRepository.save(post);
        return "redirect:/posts/" + id;
    }

    @PostMapping("/posts/{id}/delete")
    public String deletePost(@PathVariable Long id, Principal principal) {
        Optional<Post> p = postRepository.findById(id);
        if (p.isEmpty()) return "redirect:/";
        Post post = p.get();
        if (!post.getAuthor().equals(principal != null ? principal.getName() : "")) return "redirect:/";
        postRepository.delete(post);
        return "redirect:/";
    }
}
