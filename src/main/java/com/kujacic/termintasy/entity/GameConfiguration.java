package com.kujacic.termintasy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "game_configurations")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameConfiguration {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;


    @Column(name = "push_notifications")
    private Boolean pushNotifications;

    @Column(name = "summarize_deadline")
    private Boolean summarizeDeadline;


    @OneToOne(mappedBy = "gameConfiguration")
    private Tenant tenant;

    @OneToMany(mappedBy = "gameConfiguration", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Game> games = new ArrayList<>();

}
