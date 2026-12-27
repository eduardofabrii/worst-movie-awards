package com.outsera.goldenraspberry.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@NoArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int releaseYear;

    @Column(nullable = false)
    private String title;

    @ManyToMany
    private Set<Studio> studios = new HashSet<>();

    @ManyToMany
    private Set<Producer> producers = new HashSet<>();

    @Column(nullable = false)
    private boolean winner;

    public Movie(int releaseYear, String title, Set<Studio> studios, Set<Producer> producers, boolean winner) {
        this.releaseYear = releaseYear;
        this.title = title;
        this.studios = studios;
        this.producers = producers;
        this.winner = winner;
    }
}
