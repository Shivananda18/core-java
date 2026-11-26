package com.xworkz.fortishospital.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DoctorDto {

    private int doctorId;
    private String doctorName;
    private String designation;
    private String specialization;
    private String experience;
    private int fees;



/*
    @Override
    public boolean equals(Object object){

        DoctorDto doctorDto=(DoctorDto)object;
        if(this.doctorId==doctorDto.getDoctorId() && this.doctorName.equals(doctorDto.getDoctorName()) && this.designation.equals(doctorDto.getDesignation()) && this.specialization.equals(doctorDto.getSpecialization()) && this.experience.equals(doctorDto.getExperience()) && this.fees==doctorDto.getFees()){
return true;
        }
        return false;
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.doctorId,this.doctorName,this.designation,this.specialization,this.experience,this.fees);
    }

@Override
    public String toString(){

        return "doctors :{doctorId="+this.doctorId+"doctorName= "+this.doctorName+"doctorDesignation= "+this.designation+"specialization= "+this.specialization+"experience= "+this.experience+"fees= "+this.fees+"}";
}
*/

}
