package com.xworkz.ecommerce.dto.userdto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class UserDto {

    private int userId;
    private String userName;
    private  String userEmail;
    private  long userMobileNumber;
    private String password;
    private boolean isPrimeNumber;
    private String address;
    private String role; //customer,seller,Admin
}
