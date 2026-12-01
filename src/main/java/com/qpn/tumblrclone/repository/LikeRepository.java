package com.qpn.tumblrclone.repository;

import com.qpn.tumblrclone.model.Likes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Likes, Integer> {
    Optional<Likes> findByUserIdAndPostId(Integer userId, String postId);
}
