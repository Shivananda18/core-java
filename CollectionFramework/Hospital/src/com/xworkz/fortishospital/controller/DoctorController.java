package com.xworkz.fortishospital.controller;

import com.xworkz.fortishospital.dto.DoctorDto;
import com.xworkz.fortishospital.service.DoctorService;
import com.xworkz.fortishospital.service.DoctorServiceImpl;

public class DoctorController {
    DoctorService doctorService=new DoctorServiceImpl();
    public  boolean addDoctor(DoctorDto doctorDto){

        doctorService.addDoctor(doctorDto);
        return true;
    }
}
