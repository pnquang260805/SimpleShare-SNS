package com.qpn.tumblrclone.repository;

import com.qpn.tumblrclone.model.Following;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FollowingRepository extends JpaRepository<Following, Integer> {
    Optional<List<Following>> findByFollowerId(Integer followerId);
    Optional<List<Following>> findByFollowedId(Integer followedId);
    Optional<Following> findByFollowerIdAndFollowedId(Integer followerId, Integer followedId);
}
