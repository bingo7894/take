package com.example.demo.Service;

import com.example.demo.dto.MovieRequestDTO;
import com.example.demo.dto.MovieResponseDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface MovieService {
    List<MovieResponseDTO> getAllActiveMovies();

    MovieResponseDTO createMovie(@Valid MovieRequestDTO movie);

    MovieResponseDTO updateMovie(@Valid MovieRequestDTO movie, Long id);

    void deleteMovie(@Valid Long id);
}
