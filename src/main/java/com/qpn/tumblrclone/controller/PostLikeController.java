package com.qpn.tumblrclone.controller;

import com.qpn.tumblrclone.DTO.LikeResponse;
import com.qpn.tumblrclone.common.Mapping;
import com.qpn.tumblrclone.model.Likes;
import com.qpn.tumblrclone.service.PostService;
import com.qpn.tumblrclone.service.UserPostService;
import com.qpn.tumblrclone.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/posts/{postId}/likes")
public class PostLikeController {
    @Autowired private UserPostService userPostService;
    @Autowired private Mapping mapping;

    private Integer getUserId(Jwt jwt){
        return ((Number) jwt.getClaim("userId")).intValue();
    }

    @PostMapping
    public ResponseEntity<LikeResponse> like(@AuthenticationPrincipal Jwt jwt, @PathVariable String postId){
        Integer userId = getUserId(jwt);
        Likes likes = userPostService.likePost(userId, postId);
        return ResponseEntity.ok(mapping.likeResponseMapping(likes));
    }

    @DeleteMapping
    public ResponseEntity<String> unlike(@AuthenticationPrincipal Jwt jwt, @PathVariable String postId){
        Integer userId = getUserId(jwt);
        userPostService.unlikePost(userId, postId);
        return ResponseEntity.ok(String.format("User %d unlike post %s", userId, postId));
    }
}
