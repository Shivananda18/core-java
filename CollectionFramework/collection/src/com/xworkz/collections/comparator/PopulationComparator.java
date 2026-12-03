package com.xworkz.collections.comparator;

import com.xworkz.collections.dto.CountryDto;

import java.util.Comparator;

public class PopulationComparator implements Comparator<CountryDto> {
    @Override
    public int compare(CountryDto o1, CountryDto o2) {
        return (int) (o1.getPopulation()-o2.getPopulation());
    }
}
