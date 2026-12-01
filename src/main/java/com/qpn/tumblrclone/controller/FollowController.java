package com.qpn.tumblrclone.controller;

import com.qpn.tumblrclone.DTO.FollowRequest;
import com.qpn.tumblrclone.service.FollowingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@Slf4j
@RequestMapping("/api/user/follow/{otherUserId}")
public class FollowController {
    @Autowired private FollowingService followingService;

    @PostMapping
    public ResponseEntity<String> follow(@AuthenticationPrincipal Jwt jwt, @PathVariable Integer otherUserId){
        Integer userId = Integer.valueOf(jwt.getSubject());
        followingService.follow(userId, otherUserId);
        return ResponseEntity.ok("Followed successfully");
    }

    @DeleteMapping
    public ResponseEntity<String> unfollow(@AuthenticationPrincipal Jwt jwt, @PathVariable Integer otherUserId){
        Integer userId = Integer.valueOf(jwt.getSubject());
        followingService.unfollow(userId, otherUserId);
        return ResponseEntity.ok("Unfollowed successfully");
    }
}
