package com.qpn.tumblrclone.DTO;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PostResponse {
    private String id;
    private Integer userId;
    private String content;
    private LocalDateTime postedTime;
    private List<String> mediaUrl;
    private List<Integer> likedBy;
}
