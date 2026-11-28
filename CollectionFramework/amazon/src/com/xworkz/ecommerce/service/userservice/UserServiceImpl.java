package com.xworkz.ecommerce.service.userservice;

import com.xworkz.ecommerce.dao.userdao.UserDao;
import com.xworkz.ecommerce.dao.userdao.UserDaoImpl;
import com.xworkz.ecommerce.dto.userdto.UserDto;

import java.util.ArrayList;
import java.util.List;

public class UserServiceImpl implements UserService{

    UserDao userDao=new UserDaoImpl();
    @Override
    public List<UserDto> addUser(UserDto userDto) {
List<UserDto> userDtos=new ArrayList<>();
   userDao.addUser(userDto);

      return userDtos;
    }
    public  void getUserData(){
        userDao.getUserData();

    }

    @Override
    public List<UserDto> deleteUser() {


        return  userDao.deleteUser();
    }

    @Override
    public void updateUser() {

        userDao.updateUser();
    }
}
