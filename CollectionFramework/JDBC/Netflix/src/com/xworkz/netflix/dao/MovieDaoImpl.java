package com.xworkz.netflix.dao;

import com.xworkz.netflix.dto.MovieDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MovieDaoImpl implements MovieDao {
    Statement statement=null;
    @Override
    public boolean addMovie(MovieDto movieDto) {
        boolean isAdded=false;

try {
    statement = getConnection().createStatement();

    String createDb="create database if not exists netflix_db";
    statement.executeUpdate(createDb);

    String createTable="create table if not exists movie_details(" +
            "id int primary key auto_increment," +
            "user_id int," +
            "user_Name varchar(10)," +
            //"password varchar(25)," +
            "email varchar(20)," +
            "movie_name varchar(20)," +
            "ratings double," +
            "releaseYear int" +
            ")";

    statement.execute(createTable);


String insertQuery="insert into movie_details(user_id,user_name,email,movie_name,ratings,releaseYear) values("+ movieDto.getUser_id()+",'"+ movieDto.getUserName()+"','"+ movieDto.getEmail()+"','"+ movieDto.getMovieName()+"',"+movieDto.getRatings()+","+movieDto.getReleaseYear()+")";

boolean result=statement.execute(insertQuery);
statement.close();
getConnection().close();
}catch (SQLException | ClassNotFoundException e){

    e.printStackTrace();
    throw new RuntimeException();
}finally  {
    try {
        getConnection().close();
       this.statement.close();
    }catch (ClassNotFoundException | SQLException e){

    }
}
return isAdded;
    }

    @Override
    public List<MovieDto> getMovie(){
        List<MovieDto> movieDtos=new ArrayList<>();
        try {
            Statement statement=getConnection().createStatement();
            String selectQuery="select * from movie_details";
             java.sql.ResultSet resultSet =statement.executeQuery(selectQuery);

             Iterator itr=movieDtos.iterator();
           while(resultSet.next()) {

               MovieDto movieDto1=new MovieDto();
              movieDto1.setUser_id(resultSet.getInt(2));
             movieDto1.setUserName(  resultSet.getString(3));
        //     movieDto1.setPassword(resultSet.getString(4));
              movieDto1.setEmail( resultSet.getString(4));
               movieDto1.setMovieName(resultSet.getString(5));
               movieDto1.setRatings(resultSet.getDouble(6));
               movieDto1.setReleaseYear(resultSet.getInt(7));

               movieDtos.add(movieDto1);
           }

            statement.close();
            getConnection().close();

        }catch (SQLException | ClassNotFoundException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
        finally {
            try {

                getConnection().close();

            }catch (ClassNotFoundException | SQLException e){

            }
        }

        return movieDtos;

    }

    @Override
    public void deleteMovieInfo() {
        try {

            java.sql.Statement statement = getConnection().createStatement();

            String deleteQuery = "delete from movie_details where id=1";

            statement.execute(deleteQuery);
            statement.close();
            getConnection().close();
        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

    public Connection getConnection() throws ClassNotFoundException,SQLException{
        String url="jdbc:mysql://localhost:3306/netflix_db";
        String userName="root";
        String password="Shivu@2003";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection= DriverManager.getConnection(url,userName,password);

        return connection ;
    }
}
