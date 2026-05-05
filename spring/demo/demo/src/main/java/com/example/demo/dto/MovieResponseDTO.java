package com.example.demo.dto;

import com.example.demo.constant.ActiveStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MovieResponseDTO {

    private Long id;
    private String movieName;
    private String poster;
    private String genres;
    private String director;
    private String detail;

    private BigDecimal price;
    private Double score;
    private Integer duration;

    private List<String> actors;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",timezone = "UTC")
    private LocalDateTime createDate;

    private ActiveStatus isActive = ActiveStatus.Y;

}
