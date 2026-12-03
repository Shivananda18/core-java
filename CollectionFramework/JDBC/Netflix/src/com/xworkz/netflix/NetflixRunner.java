package com.xworkz.netflix;

import com.xworkz.netflix.controller.MovieController;
import com.xworkz.netflix.dto.MovieDto;

import java.util.List;

public class NetflixRunner {

    public static void main(String[] args) {

        MovieDto movieDto =new MovieDto();
        movieDto.setUser_id(5152);
        movieDto.setUserName("sachibada");
        movieDto.setEmail("bada@gmailc");
        movieDto.setPassword("shiva@548949");
        movieDto.setMovieName("Hanuman");
        movieDto.setRatings(4.5d);
        movieDto.setReleaseYear(2026);


        MovieController movieController =new MovieController();
        boolean isAdded=movieController.addMovie(movieDto);


        List<MovieDto> movieDtoList=new MovieController().getMovie();
        System.out.println(movieDtoList);

        movieController.deleteMovieInfo();


    }
}
