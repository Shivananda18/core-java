package com.xworkz.netflix.controller;

import com.xworkz.netflix.dto.MovieDto;
import com.xworkz.netflix.service.UserService;
import com.xworkz.netflix.service.UserServiceImpl;

public class UserController {

    UserService userService=new UserServiceImpl();
    public void addUser(MovieDto movieDto){
userService.addUser(movieDto);

    }
}
