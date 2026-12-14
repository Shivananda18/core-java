package com.xworkz.collections.comparator;

import com.xworkz.collections.dto.CountryDto;

import java.util.Comparator;

public class CountryNameComparator implements Comparator<CountryDto> {
    @Override
    public int compare(CountryDto o1, CountryDto o2) {
        return o1.getCountryName().compareTo(o2.getCountryName());
    }
}
