package com.qpn.tumblrclone.controller;

import com.qpn.tumblrclone.DTO.PostRequest;
import com.qpn.tumblrclone.DTO.PostResponse;
import com.qpn.tumblrclone.common.Mapping;
import com.qpn.tumblrclone.model.Post;
import com.qpn.tumblrclone.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    @Autowired
    private PostService postService;
    @Autowired
    private Mapping mapping;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PostResponse createPost(@AuthenticationPrincipal Jwt jwt,
                                   @ModelAttribute PostRequest request) {
        Integer userId = ((Number) jwt.getClaim("userId")).intValue();
        Post post = postService.createPost(userId, request);
        return mapping.postMapping(post);
    }

    @PutMapping
    public PostResponse updatePost(@RequestParam String postId, // pre-condition: đã login
                                   @RequestBody PostRequest request) {
        Post post = postService.updatePost(postId, request);
        return mapping.postMapping(post);
    }

    @DeleteMapping
    public String deletePost(@AuthenticationPrincipal Jwt jwt, @RequestParam("post-id") String postId) {
        Integer userId = ((Number) jwt.getClaim("userId")).intValue();
        postService.deletePost(userId, postId);
        return "Deleted post";
    }

    @GetMapping("/{id}")
    public PostResponse getPost(@PathVariable String id) {
        return mapping.postMapping(postService.readPost(id));
    }
}
