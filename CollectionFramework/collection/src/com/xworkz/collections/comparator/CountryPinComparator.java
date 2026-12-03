package com.xworkz.collections.comparator;

import com.xworkz.collections.dto.CountryDto;

import java.util.Comparator;

public class CountryPinComparator implements Comparator<CountryDto> {
    @Override
    public int compare(CountryDto o1, CountryDto o2) {
        return o1.getCountryPin()-o2.getCountryPin();
    }
}
