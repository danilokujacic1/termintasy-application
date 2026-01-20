package com.kujacic.termintasy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "league_team_configuration")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeamConfiguration {
    @Id
    @GeneratedValue(strategy =  GenerationType.UUID)
    private UUID id;

    @Column(name = "max_players", nullable = false, columnDefinition = "BIGINT DEFAULT 0")
    private Long maxPlayers;

    @Column(name = "bench_players", nullable = false,columnDefinition = "BIGINT DEFAULT 0")
    private Long benchPlayers;

    @Column(name = "budget")
    private Long budget;

    @Column(name = "unlimited_budget")
    private Boolean unlimited_budget;

    @Column(name = "transfers_per_round")
    private Long transfersPerRound;

    @OneToOne(mappedBy = "teamConfiguration")
    private Tenant tenant;

    @OneToOne(mappedBy = "teamConfiguration")
    private Team team;

}
