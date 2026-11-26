package com.xworkz.fortishospital.service;

import com.xworkz.fortishospital.dao.DoctorDao;
import com.xworkz.fortishospital.dao.DoctorDaoImpl;
import com.xworkz.fortishospital.dto.DoctorDto;

public class DoctorServiceImpl implements  DoctorService{
    DoctorDao doctorDao=new DoctorDaoImpl();
    @Override
    public boolean addDoctor(DoctorDto doctorDto){

     doctorDao.addDoctor(doctorDto);
        return true;
    }
}
