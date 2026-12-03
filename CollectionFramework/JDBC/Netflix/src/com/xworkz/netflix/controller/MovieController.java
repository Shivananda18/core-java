package com.xworkz.netflix.controller;

import com.xworkz.netflix.dto.MovieDto;
import com.xworkz.netflix.service.MovieService;
import com.xworkz.netflix.service.MovieServiceImpl;

import java.util.List;

public class MovieController {

    MovieService movieService =new MovieServiceImpl();
    public boolean addMovie(MovieDto movieDto){

        return movieService.addMovie(movieDto);


    }

    public List<MovieDto> getMovie(){

        return movieService.getMovie();
    }
    public void deleteMovieInfo(){
        movieService.deleteMovieInfo();
    }
}
