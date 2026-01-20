package com.kujacic.termintasy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "game_teams")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameTeam {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column()
    private String name;

    @OneToOne(mappedBy = "homeTeam")
    private Game homeGame;

    @OneToOne(mappedBy = "awayTeam")
    private Game awayGame;
}
