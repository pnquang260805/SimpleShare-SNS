package com.qpn.tumblrclone.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String username;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private String displayName;
    @Column(nullable = false)
    private String password;

    // Vẫn giữ annotation khi tự quản lý db mà ko qua hibernate
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Post> posts = new ArrayList<>();

    // Danh sách các dòng mà MÌNH là người follow
    @OneToMany(mappedBy = "follower")
    private List<Following> followings = new ArrayList<>();

    // Danh sách các dòng người khác follow mình
    // nghĩa là: "khóa ngoại nằm bên entity Following, ở field tên follower". Phía User không có cột nào cả, nó chỉ là cách xem ngược lại.
    // mappedBy = "follower" → lấy các dòng Following mà follower = mình → mình đang follow ai
    @OneToMany(mappedBy = "followed")
    private List<Following> followed = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    List<Likes> likes = new ArrayList<>();
}
