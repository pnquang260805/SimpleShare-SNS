package com.qpn.tumblrclone.controller;

import com.qpn.tumblrclone.DTO.FollowRequest;
import com.qpn.tumblrclone.service.FollowingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@Slf4j
@RequestMapping("/follow")
public class FollowController {
    @Autowired private FollowingService followingService;

    @PostMapping
    public ResponseEntity<String> follow(@AuthenticationPrincipal Jwt jwt, @RequestBody FollowRequest request){
        Integer userId = Integer.valueOf(jwt.getSubject());
        followingService.follow(userId, request);
        return ResponseEntity.ok("Followed successfully");
    }

    @DeleteMapping
    public ResponseEntity<String> unfollow(@AuthenticationPrincipal Jwt jwt, @RequestBody FollowRequest request){
        Integer userId = Integer.valueOf(jwt.getSubject());
        followingService.unfollow(userId, request);
        return ResponseEntity.ok("Unfollowed successfully");
    }
}
