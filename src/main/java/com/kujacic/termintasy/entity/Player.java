package com.kujacic.termintasy.entity;

import com.kujacic.termintasy.model.PlayerPosition;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "players")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column()
    private String name;

    @Enumerated(EnumType.STRING)
    @Column()
    private PlayerPosition position;

    @ManyToMany(mappedBy = "players")
    private List<Team> teams = new ArrayList<>();

    @Column()
    private Long points;

    @Column()
    private Long price;

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Competitor> competitors = new ArrayList<>();

}
