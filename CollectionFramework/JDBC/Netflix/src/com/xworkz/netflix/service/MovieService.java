package com.xworkz.netflix.service;

import com.xworkz.netflix.dto.MovieDto;

import java.util.List;

public interface MovieService {

    boolean addMovie(MovieDto movieDto);

    List<MovieDto> getMovie();
    void deleteMovieInfo();
}
