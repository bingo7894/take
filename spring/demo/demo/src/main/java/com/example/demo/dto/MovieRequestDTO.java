package com.example.demo.dto;

import com.example.demo.constant.ActiveStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MovieRequestDTO {

    @NotBlank(message = "movieName can't Empty")
    private String movieName;

    @NotBlank(message = "poster can't Empty")
    private String poster;

    @NotBlank(message = "director can't Empty")
    private String director;

    @NotBlank(message = "genres can't Empty")
    private String genres;

    @NotBlank(message = "detail can't Empty")
    private String detail;

    @NotNull(message = "createDate can't Empty")
    private LocalDateTime createDate;

    @NotNull(message = "price can't Empty")
    @Min(value = 0, message = "price can't < 0")
    private BigDecimal price;

    @NotNull(message = "score can't Empty")
    @DecimalMin(value = "0.0", message = "score can't < 0.0")
    @DecimalMax(value = "10.0", message = "score can't > 10.0")
    private Double score;

    @NotNull(message = "duration can't Empty")
    private Integer duration;

    @NotEmpty(message = "actors can't Empty")
    private List<String> actors;

    private ActiveStatus isActive = ActiveStatus.Y;

}
