package com.xworkz.netflix.dao;

import com.xworkz.netflix.dto.MovieDto;

import java.util.List;

public interface MovieDao {

    boolean  addMovie(MovieDto movieDto);

    List<MovieDto> getMovie();


    void deleteMovieInfo();
}
