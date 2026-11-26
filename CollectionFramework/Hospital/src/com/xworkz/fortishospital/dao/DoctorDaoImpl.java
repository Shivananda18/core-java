package com.xworkz.fortishospital.dao;

import com.xworkz.fortishospital.dto.DoctorDto;

import java.sql.*;

public class DoctorDaoImpl implements  DoctorDao{

    @Override
    public boolean addDoctor(DoctorDto doctorDto){

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Statement statement=getConnection().createStatement();
            String createTable="create table doctor(" +
                    "id int primary key auto_increment," +
                    "doctor_id int," +
                    "doctor_name varchar(20)," +
                    "doctor_designation varchar(20)," +
                    "doctor_specialization varchar(20)," +
                    "doctor_experience varchar(10)," +
                    "doctor_fees int," +
                    ")";
            statement.execute(createTable);
            statement.close();
            getConnection().close();

            java.sql.Statement statement1 =getConnection().createStatement();
            String insertQuery="insert into doctor values("+doctorDto.getDoctorId()+",'"+doctorDto.getDoctorName()+"','"+doctorDto.getDesignation()+"','"+doctorDto.getSpecialization()+"','"+doctorDto.getExperience()+"',"+doctorDto.getFees()+")";

            ResultSet resultSet =statement.executeQuery(insertQuery);

            while (resultSet.next()){
                System.out.println(resultSet.getInt(1));
                System.out.println(resultSet.getInt(2));
                System.out.println(resultSet.getString(3));
                System.out.println(resultSet.getString(4));
                System.out.println(resultSet.getString(5));
                System.out.println(resultSet.getString(6));
                System.out.println(resultSet.getInt(7));
            }

        }catch (ClassNotFoundException |SQLException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
        return true;
        }
        public Connection getConnection()throws SQLException {
        String url="jdbc:mysql://localhost:3306/hospital_db";
        String userName="root";
        String password="Shivu@2003";
        Connection connection=DriverManager.getConnection(url,userName,password);
        return connection;
        }


}
