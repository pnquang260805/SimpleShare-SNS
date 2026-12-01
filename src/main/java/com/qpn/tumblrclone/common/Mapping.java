package com.qpn.tumblrclone.common;

import com.qpn.tumblrclone.DTO.FollowRequest;
import com.qpn.tumblrclone.DTO.LikeResponse;
import com.qpn.tumblrclone.DTO.PostResponse;
import com.qpn.tumblrclone.DTO.UserResponse;
import com.qpn.tumblrclone.model.Following;
import com.qpn.tumblrclone.model.Likes;
import com.qpn.tumblrclone.model.Post;
import com.qpn.tumblrclone.model.User;
import com.qpn.tumblrclone.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Mapping {
//    @Bean Để thì nó sẽ có autowired
    @Autowired private S3Service s3Service;
    public PostResponse postMapping(Post post){
        return PostResponse.builder()
                .id(post.getId())
                .content(post.getContent())
                .mediaUrl(post.getMediaUrl().stream().map(s3Service::generatePresignedUrl).toList())
                .postedTime(post.getPostedTime())
                .userId(post.getUser().getId())
                .likedBy(post.getLikes().stream().map(x -> x.getUser().getId()).toList())
                .build();
    }

    public UserResponse userResponseMapping(User user){
        return UserResponse.builder()
                .postResponses(user.getPosts().stream().map(this::postMapping).toList())
                .followingIds(user.getFollowings().stream().map(x -> x.getFollowed().getId()).toList()) // mình đang theo dõi
                .username(user.getUsername())
                .id(user.getId())
                .email(user.getEmail())
                .displayName(user.getDisplayName())
                .likedPost(user.getLikes().stream().map(x -> x.getPost().getId()).toList())
                .build();
    }

    public LikeResponse likeResponseMapping(Likes like){
        return LikeResponse.builder()
                .postId(like.getPost().getId())
                .userId(like.getUser().getId())
                .build();
    }
}
