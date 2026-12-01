package com.qpn.tumblrclone.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LikeResponse {
    private Integer userId;
    private String postId;
}
