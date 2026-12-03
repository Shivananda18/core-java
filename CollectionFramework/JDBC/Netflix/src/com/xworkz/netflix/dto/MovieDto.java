package com.xworkz.netflix.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode

public class MovieDto {


    private  int user_id;
    private String userName;
    private  String email;
    private String password;
    private String movieName;
    private double ratings;
    private  int releaseYear;

}
