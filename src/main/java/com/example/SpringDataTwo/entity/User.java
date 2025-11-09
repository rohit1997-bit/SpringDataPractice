package com.example.SpringDataTwo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    @JsonIgnore
    private String password;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.MERGE, CascadeType.PERSIST , CascadeType.REMOVE})
    @ToString.Exclude
    private List<Post> post = new ArrayList<>();

    public void addPost(Post post) {
        this.post.add(post);
        post.setUser(this);
    }

    public void removePost(Post post){
        this.post.remove(post);
        post.setUser(null);
    }

}
