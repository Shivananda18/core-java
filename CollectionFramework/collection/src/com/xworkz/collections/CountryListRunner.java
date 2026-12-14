package com.xworkz.collections;

import com.xworkz.collections.comparator.CountryNameComparator;
import com.xworkz.collections.comparator.CountryPinComparator;
import com.xworkz.collections.comparator.PopulationComparator;
import com.xworkz.collections.comparator.PrimeMinisterComparator;
import com.xworkz.collections.dto.CountryDto;

import java.util.*;
import java.util.stream.Collectors;

public class CountryListRunner {

    public static void main(String[] args) {


        List<CountryDto> countryDtoList=new ArrayList<CountryDto>();
        countryDtoList.add(new CountryDto(2,"amith",1,"Modi",500.0));
        countryDtoList.add(new CountryDto(1,"shrilanka",656,"arfsdwes",502));

        countryDtoList.stream().forEach(System.out::println);
long o=countryDtoList.stream().count();
        System.out.println("count : "+o);

        System.out.println("CountryNameComparator ");
        //Collections.sort(countryDtoList,new CountryNameComparator());
       countryDtoList.stream().sorted(new CountryNameComparator()).forEach(System.out::println);

        System.out.println("CountryPinComparator");
       countryDtoList.stream().sorted(new CountryPinComparator()).forEach(System.out::println);
      // Collections.sort(countryDtoList,new CountryPinComparator());
        System.out.println("population Comparator");
       countryDtoList.stream().sorted(new PopulationComparator()).forEach(System.out::println);
//Collections.sort(countryDtoList,new PopulationComparator());
        System.out.println("PrimeMinisterComparator");
        countryDtoList.stream().sorted(new PrimeMinisterComparator()).forEach(System.out::println);



    }

}

