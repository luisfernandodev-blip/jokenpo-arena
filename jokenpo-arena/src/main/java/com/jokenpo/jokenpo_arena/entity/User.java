package com.jokenpo.jokenpo_arena.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@OneToMany(mappedBy = "user")
private List<Match> matches;


@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String username;

    private String email;

    private String password;

    private String avatarUrl;

    private LocalDateTime createdAt;

}