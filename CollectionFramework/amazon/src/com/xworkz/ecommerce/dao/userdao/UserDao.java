package com.xworkz.ecommerce.dao.userdao;

import com.xworkz.ecommerce.dto.userdto.UserDto;

import java.util.List;

public interface UserDao {

    List<UserDto> addUser(UserDto userDto);
    void getUserData();

   List<UserDto> deleteUser();

   void updateUser();

}
