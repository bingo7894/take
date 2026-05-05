package com.example.demo.Entity;

import com.example.demo.constant.ActiveStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Movies")
@Data
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "movie_name")
    private String movieName;

    @Column(length = 1000)
    private String poster;

    private String genres;

    private String director;

    @Column(columnDefinition = "Text")
    private String detail;

    @Column(precision = 10,scale = 2)
    private BigDecimal price;

    private Double score;

    private Integer duration;

    @Column(name = "create_date")
    private LocalDateTime createDate;

    @ElementCollection
    @CollectionTable(name = "movie_actors",joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "actor_name")
    private List<String> actors;

    @Enumerated(EnumType.STRING)
    @Column(name = "is_active")
    private ActiveStatus isActive = ActiveStatus.Y;

}
