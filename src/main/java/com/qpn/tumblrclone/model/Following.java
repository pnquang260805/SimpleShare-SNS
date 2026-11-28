package com.qpn.tumblrclone.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "following")
public class Following {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer rowId;

    @ManyToOne
    @JoinColumn(name = "follower_id") // FK, đặt tên cột là gì cũng đc, ko quan trọng
    User follower; // người đi follow

    @ManyToOne
    @JoinColumn(name = "followed_id")
    User followed; // người được follow

    LocalDateTime createdAt;
}
