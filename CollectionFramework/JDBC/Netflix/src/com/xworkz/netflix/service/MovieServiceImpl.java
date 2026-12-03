package com.xworkz.netflix.service;

import com.xworkz.netflix.dao.MovieDao;
import com.xworkz.netflix.dao.MovieDaoImpl;
import com.xworkz.netflix.dto.MovieDto;

import java.util.List;

public class MovieServiceImpl implements MovieService {
    MovieDao movieDao =new MovieDaoImpl();

    @Override
    public boolean addMovie(MovieDto movieDto) {

        return  movieDao.addMovie(movieDto);
    }

    @Override
    public List<MovieDto> getMovie() {
        return movieDao.getMovie();
    }

    @Override
    public void deleteMovieInfo() {

        movieDao.deleteMovieInfo();
    }
}
