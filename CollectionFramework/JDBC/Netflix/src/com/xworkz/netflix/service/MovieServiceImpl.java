package com.xworkz.netflix.service;

import com.xworkz.netflix.dao.UserDao;
import com.xworkz.netflix.dao.UserDaoImpl;
import com.xworkz.netflix.dto.MovieDto;

public class UserServiceImpl implements  UserService{
    UserDao userDao=new UserDaoImpl();
    @Override
    public void addUser(MovieDto movieDto) {
        userDao.addUser(movieDto);

    }
}
