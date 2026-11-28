package com.xworkz.ecommerce.controller;

import com.xworkz.ecommerce.dao.userdao.UserDao;
import com.xworkz.ecommerce.dto.userdto.UserDto;
import com.xworkz.ecommerce.service.userservice.UserService;
import com.xworkz.ecommerce.service.userservice.UserServiceImpl;

import java.util.ArrayList;
import java.util.List;

public class UserController {
    UserService userService=new UserServiceImpl();
   public List<UserDto> addUser(UserDto userDto){
       List<UserDto> userDtos=new ArrayList<>();

        userService.addUser(userDto);

        return userDtos;
    }

    public  void getUserData(){
        userService.getUserData();
    }
    public  List<UserDto> deleteUser(){


       return userService.deleteUser();
    }
    public void updateUser(){

       userService.updateUser();
    }
}
