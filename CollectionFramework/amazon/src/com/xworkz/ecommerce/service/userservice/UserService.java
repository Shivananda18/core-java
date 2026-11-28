package com.xworkz.ecommerce.service.userservice;

import com.xworkz.ecommerce.dto.userdto.UserDto;

import java.util.List;

public interface UserService {

    List<UserDto> addUser(UserDto userDto);
    void getUserData();

    List<UserDto> deleteUser();

    void updateUser();
}
