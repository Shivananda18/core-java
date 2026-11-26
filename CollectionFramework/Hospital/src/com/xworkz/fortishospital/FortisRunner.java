package com.xworkz.fortishospital;

import com.xworkz.fortishospital.controller.DoctorController;
import com.xworkz.fortishospital.dto.DoctorDto;

public class FortisRunner {

    public static void main(String[] args) {


        DoctorDto doctorDto=new DoctorDto();
        doctorDto.setDoctorId(1);
        doctorDto.setDoctorName("dr.javad");
        doctorDto.setDesignation("principle");
        doctorDto.setSpecialization("cardiologist");
        doctorDto.setExperience("4 years");
        doctorDto.setFees(3000);

        DoctorController doctorController=new DoctorController();
        doctorController.addDoctor(doctorDto);
    }
}
