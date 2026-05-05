package com.example.demo.Service.ServiceImpl;

import com.example.demo.Entity.Movie;
import com.example.demo.Service.MovieService;
import com.example.demo.constant.ActiveStatus;
import com.example.demo.repository.MovieRepository;
import com.example.demo.dto.MovieRequestDTO;
import com.example.demo.dto.MovieResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;


    @Override
    public List<MovieResponseDTO> getAllActiveMovies() {
        return movieRepository.findByIsActive(ActiveStatus.Y).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private MovieResponseDTO convertToDTO(Movie movie){

        MovieResponseDTO dto = new MovieResponseDTO();
        dto.setId(movie.getId());
        dto.setMovieName(movie.getMovieName());
        dto.setPoster(movie.getPoster());
        dto.setGenres(movie.getGenres());
        dto.setDirector(movie.getDirector());
        dto.setDetail(movie.getDetail());
        dto.setPrice(movie.getPrice());
        dto.setScore(movie.getScore());
        dto.setDuration(movie.getDuration());
        dto.setActors(movie.getActors());
        dto.setCreateDate(movie.getCreateDate());
        return dto;
    }

    @Override
    public MovieResponseDTO createMovie(MovieRequestDTO request) {

        Movie movie = new Movie();
        movie.setMovieName(request.getMovieName());
        movie.setPoster(request.getPoster());
        movie.setGenres(request.getGenres());
        movie.setDirector(request.getDirector());
        movie.setDetail(request.getDetail());
        movie.setPrice(request.getPrice());
        movie.setDuration(request.getDuration());
        movie.setScore(request.getScore());
        movie.setCreateDate(request.getCreateDate());
        movie.setActors(request.getActors());

        Movie savedMovie = movieRepository.save(movie);
        return convertToDTO(savedMovie);
    }

    @Override
    public MovieResponseDTO updateMovie(MovieRequestDTO request, Long id) {

        Movie existingMovie = movieRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Not Found" + id));

        existingMovie.setMovieName(request.getMovieName());
        existingMovie.setPoster(request.getPoster());
        existingMovie.setDirector(request.getDirector());
        existingMovie.setGenres(request.getGenres());
        existingMovie.setDetail(request.getDetail());
        existingMovie.setDuration(request.getDuration());
        existingMovie.setPrice(request.getPrice());
        existingMovie.setScore(request.getScore());
        existingMovie.setCreateDate(request.getCreateDate());
        existingMovie.setActors(request.getActors());

        Movie updatedMovie = movieRepository.save(existingMovie);
        return convertToDTO(updatedMovie);
    }

    @Override
    public void deleteMovie(Long id) {

        Movie existingMovie = movieRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Not found" + id));

        existingMovie.setIsActive(ActiveStatus.N);

        movieRepository.save(existingMovie);
    }
}
