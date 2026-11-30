package com.xworkz.collections.dto;

import lombok.*;

@Getter
@Setter
@ToString
@EqualsAndHashCode

public class CountryDto implements Comparable<CountryDto> {

    private int id;
    private String countryName;
    private  int countryPin;
    private String primeMinister;
    private double population;

public CountryDto(int id,String countryName,int countryPin,String primeMinister,double population){
   this.id=id;
    this.countryName=countryName;
    this.countryPin=countryPin;
    this.population=population;
    this.primeMinister=primeMinister;
}
    @Override
    public int compareTo(CountryDto o) {
        return this.getId()-o.getId();
    }

}
