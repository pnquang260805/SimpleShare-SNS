package com.qpn.tumblrclone.service;

import com.qpn.tumblrclone.DTO.FollowRequest;
import com.qpn.tumblrclone.model.Following;
import com.qpn.tumblrclone.model.User;
import com.qpn.tumblrclone.repository.FollowingRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
public class FollowingService {
    @Autowired private FollowingRepository followingRepository;
    @Autowired private UserService userService;

    public void follow(Integer followerId, FollowRequest request){ // followerId is "me"
        if(followerId.equals(request.getFollowedId())){
            throw new RuntimeException("You cannot follow you");
        }
        // Không cần userservice để lấy người A và thêm người B
        User follower = userService.findById(followerId);
        User followed = userService.findById(request.getFollowedId());
        Following f = new Following();
        f.setFollowed(followed);
        f.setFollower(follower);
        f.setCreatedAt(LocalDateTime.now());
        followingRepository.save(f);
        log.info(String.format("User %d followed user %d", followerId, request.getFollowedId()));
    }

    public void unfollow(Integer followerId, FollowRequest request){
        if(followerId.equals(request.getFollowedId())){
            throw new RuntimeException("You cannot unfollow you");
        }
        Following following = followingRepository.findByFollowerIdAndFollowedId(followerId, request.getFollowedId()).orElseThrow(() -> new RuntimeException("Cannot find record"));
        followingRepository.delete(following);
        log.info(String.format("User %d unfollowed user %d", followerId, request.getFollowedId()));
    }
}
