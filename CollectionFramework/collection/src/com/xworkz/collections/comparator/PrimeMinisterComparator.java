package com.xworkz.collections.comparator;

import com.xworkz.collections.dto.CountryDto;

import java.util.Comparator;

public class PrimeMinisterComparator implements Comparator<CountryDto> {
    @Override
    public int compare(CountryDto o1, CountryDto o2) {
        return o2.getPrimeMinister().compareTo(o1.getPrimeMinister());
    }
}
