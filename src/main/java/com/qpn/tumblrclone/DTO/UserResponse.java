package com.qpn.tumblrclone.DTO;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class UserResponse {
    private Integer id;
    private String username;
    private String email;
    private String displayName;
    private List<PostResponse> postResponses;
    private List<Integer> followingIds;
    private List<String> likedPost;
}
