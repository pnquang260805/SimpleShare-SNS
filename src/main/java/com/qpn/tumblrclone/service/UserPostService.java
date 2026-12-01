package com.qpn.tumblrclone.service;

import com.nimbusds.jose.JOSEException;
import com.qpn.tumblrclone.common.JWTUtil;
import com.qpn.tumblrclone.model.Likes;
import com.qpn.tumblrclone.model.Post;
import com.qpn.tumblrclone.model.User;
import com.qpn.tumblrclone.repository.LikeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.List;

@Service
@Slf4j
public class UserPostService {
    // Dùng để xử lý Circular Dependencies
    @Autowired private UserService userService;
    @Autowired private PostService postService;
    @Autowired private S3Service s3Service;
    @Autowired private LikeRepository likeRepository;

    public void deleteUser(Integer userId){
        User user = userService.findById(userId);
        List<String> postsId = user.getPosts().stream().map(Post::getId).toList();
        for(String postId : postsId){
            s3Service.deleteObjects(userId, postId);
        }
        postService.deletePosts(user.getPosts());
        userService.deleteUser(user);
    }

    public Likes likePost(Integer userId, String postId){
        Post post = postService.findPostById(postId);
        User user = userService.findById(userId);
        Likes likes = new Likes();
        likes.setPost(post);
        likes.setUser(user);
        likeRepository.save(likes);
        log.info(String.format("User %d liked %s", userId, postId));
        return likes;
    }

    public void unlikePost(Integer userId, String postId){
        if(!postService.checkPostExist(postId) || !userService.checkUserExist(userId)){
            throw new RuntimeException("User or post not found");
        }
        Likes likes = likeRepository.findByUserIdAndPostId(userId, postId).orElseThrow(() -> new RuntimeException("Error when find user and post"));
        likeRepository.delete(likes);
    }
}
