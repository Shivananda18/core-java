package com.xworkz.collections.colletion;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CountryRunner {

    public static void main(String[] args) {

        List<String> countries=new ArrayList<>();
        countries.add("India");
        countries.add("United States");
        countries.add("United Kingdom");
        countries.add("Canada");
        countries.add("Australia");
        countries.add("Germany");
        countries.add("France");
        countries.add("Japan");
        countries.add("China");
        countries.add("South Korea");
        countries.add("Singapore");
        countries.add("Malaysia");
        countries.add("Indonesia");
        countries.add("Thailand");
        countries.add("Sri Lanka");
        countries.add("Nepal");
        countries.add("Bangladesh");
        countries.add("Pakistan");
        countries.add("United Arab Emirates");
        countries.add("Saudi Arabia");
        countries.add("Qatar");
        countries.add("Kuwait");
        countries.add("Oman");
        countries.add("New Zealand");
        countries.add("Brazil");
        countries.add("Argentina");
        countries.add("Mexico");
        countries.add("South Africa");
        countries.add("Nigeria");
        countries.add("Egypt");
        countries.add("Italy");
        countries.add("Spain");
        countries.add("Switzerland");
        countries.add("Netherlands");
        countries.add("Sweden");
        countries.add("Norway");
        countries.add("Russia");
        countries.add("Turkey");
        countries.add("Ireland");
        countries.add("Portugal");
        countries.add("Greece");
        countries.add("Afghanistan");
        countries.add("Bhutan");
        countries.add("Maldives");
        countries.add("Vietnam");
        countries.add("Philippines");
        countries.add("Cambodia");
        countries.add("Myanmar");
        countries.add("Kenya");
        countries.add("Ethiopia");

     List list =countries.stream().filter((country)-> country.startsWith("I") ).collect(Collectors.toList());

        System.out.println(list);

        long count=countries.stream().count();

        System.out.println("count countries : "+count);

        countries.stream().forEach(System.out::println);


        List<String> list1=countries.stream().filter((country)->country.endsWith("a")).collect(Collectors.toList());
        System.out.println("ending with a : "+list1);


  java.lang.Object limit =Arrays.stream(countries.stream().limit(5).toArray()).collect(Collectors.toList());
        System.out.println(limit);

        Optional first=countries.stream().findAny();
        System.out.println("findFirst : "+first);


    }
}
