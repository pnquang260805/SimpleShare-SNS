package com.qpn.tumblrclone.service;

import com.nimbusds.jose.JOSEException;
import com.qpn.tumblrclone.common.JWTUtil;
import com.qpn.tumblrclone.model.Post;
import com.qpn.tumblrclone.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.List;

@Service
public class UserPostService {
    // Dùng để xử lý Circular Dependencies
    @Autowired private UserService userService;
    @Autowired private PostService postService;
    @Autowired private S3Service s3Service;

    public void deleteUser(Integer userId){
        User user = userService.findById(userId);
        List<String> postsId = user.getPosts().stream().map(Post::getId).toList();
        for(String postId : postsId){
            s3Service.deleteObjects(userId, postId);
        }
        postService.deletePosts(user.getPosts());
        userService.deleteUser(user);
    }
}
