package com.example.blog.controller;

import com.example.blog.model.Post;
import com.example.blog.repository.PostRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PostRepository postRepository;

    @BeforeEach
    void setup() {
        postRepository.deleteAll();
    }

    @Test
    void testRegisterUser() throws Exception {
        mockMvc.perform(post("/api/register")
                        .param("username", "testuser")
                        .param("password", "password123"))
                .andExpect(status().isOk());
    }

    @Test
    void testCreateAndGetPosts() throws Exception {
        // Create post
        String postJson = "{\"title\":\"My First Post\",\"content\":\"Hello world\"}";

        mockMvc.perform(post("/api/posts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(postJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.title", is("My First Post")))
                .andExpect(jsonPath("$.content", is("Hello world")))
                .andExpect(jsonPath("$.author", is("Anonymous")));

        // Get posts
        mockMvc.perform(get("/api/posts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].title", is("My First Post")));
    }

    @Test
    void testGetPostById() throws Exception {
        Post post = new Post("Sample Post", "Sample Content", "AuthorX");
        Post saved = postRepository.save(post);

        mockMvc.perform(get("/api/posts/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("Sample Post")))
                .andExpect(jsonPath("$.content", is("Sample Content")));
    }

    @Test
    void testUpdatePost() throws Exception {
        Post post = new Post("Old Title", "Old Content", "AuthorX");
        Post saved = postRepository.save(post);

        String updateJson = "{\"title\":\"New Title\",\"content\":\"New Content\"}";

        mockMvc.perform(put("/api/posts/" + saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title", is("New Title")))
                .andExpect(jsonPath("$.content", is("New Content")));
    }

    @Test
    void testAddComment() throws Exception {
        Post post = new Post("Post for comments", "Content", "AuthorY");
        Post saved = postRepository.save(post);

        String commentJson = "{\"content\":\"Nice post!\"}";

        mockMvc.perform(post("/api/posts/" + saved.getId() + "/comments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(commentJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.content", is("Nice post!")))
                .andExpect(jsonPath("$.author", is("Anonymous")));
    }
}
