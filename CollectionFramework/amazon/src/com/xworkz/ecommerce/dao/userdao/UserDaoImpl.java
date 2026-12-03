package com.xworkz.ecommerce.dao.userdao;

import com.xworkz.ecommerce.dto.userdto.UserDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao{
    @Override
    public List<UserDto> addUser(UserDto userDto) {

        List<UserDto> userDtos=new ArrayList<>();
        UserDto userDto1=null;


        try{


           // Connection connection= DriverManager.getConnection(url,userName,password);

            java.sql.Statement statement =getConnection().createStatement();

            String createTable="create table if not exists user_info(" +
                    "id int primary key auto_increment," +
                    "user_id varchar(20)," +
                    "user_name varchar(20)," +
                    "user_email varchar(25)," +
                    "user_mobile_number bigInt," +
                    "user_password varchar(30)," +
                    "is_prime_number boolean," +
                    "address varchar(50)," +
                    "user_role varchar(15)"+
            ")";

            statement.execute(createTable);


        //    java.sql.Statement statement1 =connection.createStatement();
            Statement statement1=getConnection().createStatement();
            String insertValue="insert into user_info(user_id,user_name,user_email,user_mobile_number,user_password,is_prime_number,address,user_role) values('"+userDto.getUserId()+"','"+userDto.getUserName()+"','"+userDto.getUserEmail()+"',"+userDto.getUserMobileNumber()+",'"+userDto.getPassword()+"',"+userDto.isPrimeNumber()+",'"+userDto.getAddress()+"','"+userDto.getRole()+"')";

            statement1.execute(insertValue);
          //  connection.close();

    }catch (ClassNotFoundException exception){
            exception.printStackTrace();
            throw new RuntimeException();
        }catch (SQLException exception){
            exception.printStackTrace();
            throw new RuntimeException();
        }
return userDtos;
    }
    public  void getUserData(){
        try{
       Statement statement =getConnection().createStatement();
       String selectQuery="select * from user_info";
      ResultSet rowData = statement.executeQuery(selectQuery);

          while (rowData.next()) {//point to 1 row data.
              System.out.println(rowData.getInt(1));
              System.out.println(rowData.getInt(2));
              System.out.println(rowData.getString(3));
              System.out.println(rowData.getString(4));
              System.out.println(rowData.getLong(5));
              System.out.println(rowData.getString(6));
              System.out.println(rowData.getBoolean(7));
              System.out.println(rowData.getString(8));
              System.out.println(rowData.getString(9));
          }

    }catch (SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    @Override
    public List<UserDto> deleteUser() {
        List<UserDto> userDtoList=new ArrayList<>();
        try {
            Statement statement = getConnection().createStatement();

      String delete="delete from  user_info where id=1";

            statement.execute(delete);
            statement.close();
            getConnection().close();

        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
     return userDtoList;
    }

    @Override
    public void updateUser(){
        try {
            Statement statement = getConnection().createStatement();

            String update="update user_info set user_name='shashi' where id=9";
            statement.executeUpdate(update);
            statement.close();
            getConnection().close();


        }catch (SQLException |ClassNotFoundException e){
            e.printStackTrace();
            throw  new RuntimeException();
        }
    }

    public  Connection getConnection()throws SQLException ,ClassNotFoundException{
        String url="jdbc:mysql://localhost:3306/amazon_db";
        String userName="root";
        String password="Shivu@2003";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection= DriverManager.getConnection(url,userName,password);

        return connection;
    }
}
