package com.kujacic.termintasy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "teams")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;

    @Column(name = "free_hit")
    private Integer freeHit;
    @Column(name = "free_hit_active")
    private Boolean freeHitActive;

    @Column(name = "wild_card")
    private Boolean wildCard;
    @Column(name = "wild_card_active")
    private Boolean wildCardActive;

    @Column(name = "triple_captain")
    private Boolean tripleCaptain;
    @Column(name = "triple_captain_active")
    private Boolean tripleCaptainActive;

    @Column(name = "bench_boost")
    private Boolean benchBoost;
    @Column(name = "bench_boost_active")
    private Boolean benchBoostActive;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "team_configuration_id", referencedColumnName = "id")
    private TeamConfiguration teamConfiguration;

    @ManyToMany
    @JoinTable(
            name = "team_players",
            joinColumns = @JoinColumn(name = "team_id"),
            inverseJoinColumns = @JoinColumn(name = "player_id")
    )
    private List<Player> players = new ArrayList<>();
}
