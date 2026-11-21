package com.qpn.tumblrclone.controller;

import com.qpn.tumblrclone.DTO.UserResponse;
import com.qpn.tumblrclone.common.JWTUtil;
import com.qpn.tumblrclone.common.Mapping;
import com.qpn.tumblrclone.model.User;
import com.qpn.tumblrclone.service.UserPostService;
import com.qpn.tumblrclone.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user") // Đây mới là routing
public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired private UserService userService;
    @Autowired private Mapping mapping;
    @Autowired private UserPostService userPostService;
    @Autowired private JWTUtil jwtUtil;

    @PostMapping("/register")
    public UserResponse createUser(@RequestBody User u){
        User user = userService.createUser(u);
        return mapping.userResponseMapping(user);
    }

    @GetMapping
    public List<UserResponse> findAllUser(){
        return userService.getAllUser().stream().map(user -> mapping.userResponseMapping(user)).toList();
    }

    @GetMapping("/me")
    public UserResponse findMe(@AuthenticationPrincipal Jwt jwt){
        Integer userId = Integer.valueOf(jwt.getSubject());
        User user = userService.findById(userId);
        log.info(String.format("Find user %d", userId));
        return mapping.userResponseMapping(user);
    }

    @DeleteMapping
    public String deleteUser(@AuthenticationPrincipal Jwt jwt)  {
        Integer userId = Integer.valueOf(jwt.getSubject());
        userPostService.deleteUser(userId);
        return "Done";
    }
}
