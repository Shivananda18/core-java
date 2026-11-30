package com.xworkz.netflix.dao;

import com.xworkz.netflix.dto.MovieDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDaoImpl implements UserDao {
    @Override
    public void addUser(MovieDto movieDto) {
try {
    Statement statement = getConnection().createStatement();

    String createDb="create database if not exists netflix_db";
    statement.executeUpdate(createDb);

    String createTable="create table if not exists movie_details(" +
            "id int primary key auto_increment," +
            "user_id long," +
            "user_Name varchar(10)," +
            "email varchar(20)," +
            "mobile_number long" +
            ")";

    statement.execute(createTable);

String insertQuery="insert into user_details(user_id,user_name,email,mobile_number) values("+ movieDto.getId()+",'"+ movieDto.getUserName()+"','"+ movieDto.getEmail()+"',"+ movieDto.getPassword()+")";

statement.execute(insertQuery);
}catch (SQLException | ClassNotFoundException e){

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
