package com.jokenpo.jokenpo_arena.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "match_rounds")
public class MatchRound {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String playerMove;

    private String result;

    private LocalDateTime playedAt;

    @ManyToOne
    @JoinColumn(name = "match_id")
    private Match match;

}