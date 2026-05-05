package com.example.demo.repository;

import com.example.demo.Entity.Movie;
import com.example.demo.constant.ActiveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie,Long> {
    List<Movie> findByIsActive(ActiveStatus activeStatus);
}
