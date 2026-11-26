package com.xworkz.hospital.fortisHospitalImpl;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Arrays;
import java.util.List;
@Getter
@Setter
@ToString
@EqualsAndHashCode

public class Doctors {

    private int doctorId;
    private String doctorName;
    private String designation;
    private String[] specialization;
    private String experience;
    private int fees;

}

