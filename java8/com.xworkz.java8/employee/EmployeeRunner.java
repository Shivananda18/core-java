package employee;

import employee.constant.Gender;
import employee.dto.EmployeeDto;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeRunner {

    public static void main(String[] args) {

        List<EmployeeDto> employeeList = Arrays.asList(
                new EmployeeDto("Aarav", "Virat", 28, Gender.MALE, "IT", 75000.0, 2021),
                new EmployeeDto("Priya", "Nair", 32, Gender.FEMALE, "HR", 68000.0, 2019),
                new EmployeeDto("Rohan", "Abhishek Sharma", 25, Gender.MALE, "Finance", 55000.0, 2023),
                new EmployeeDto("Ananya", "Rao", 30, Gender.FEMALE, "Marketing", 72000.0, 2020),
                new EmployeeDto("Vikram", "Reddy", 35, Gender.MALE, "IT", 95000.0, 2017),
                new EmployeeDto("Sneha", "Patel", 27, Gender.FEMALE, "Sales", 62000.0, 2022),
                new EmployeeDto("Karthik", "Iyer", 40, Gender.MALE, "Operations", 110000.0, 2015),
                new EmployeeDto("Meera", "Menno", 29, Gender.FEMALE, "IT", 82000.0, 2020),
                new EmployeeDto("Siddhartha", "Joshi", 31, Gender.MALE, "Finance", 78000.0, 2019),
                new EmployeeDto("Divya", "Kulkarni", 26, Gender.FEMALE, "HR", 58000.0, 2023)
        );


           employeeList.stream().sorted((o1, o2) ->o1.getFirstName().compareTo(o2.getFirstName())).collect(Collectors.toList()).forEach(System.out::println);

        employeeList.stream().map(employeeDto -> employeeDto.getAge()).distinct().forEach(System.out::println);

        List<EmployeeDto> gender=employeeList.stream().filter(employeeDto -> employeeDto.getGender().equals(Gender.MALE)).collect(Collectors.toList());

        System.out.println(gender);

        employeeList.stream().map(employeeDto -> employeeDto.getSalary()).distinct().forEach(System.out::println);

        List<EmployeeDto> list=employeeList.stream().filter(employeeDto -> employeeDto.getGender().equals(Gender.FEMALE)).collect(Collectors.toList());
        System.out.println(list);

        //employeeList.stream().collect(Collectors.groupingBy(EmployeeDto::getDepartment, Collectors.maxBy(Comparator.comparingDouble(EmployeeDto::getSalary)))).forEach(System.out::printf);

        Map<String, Optional<EmployeeDto>> maxSalaryByDept = employeeList.stream().collect(Collectors.groupingBy(EmployeeDto::getDepartment,Collectors.maxBy(Comparator.comparingDouble(EmployeeDto::getSalary))));

       maxSalaryByDept.forEach((dept, emp) ->System.out.println(dept + " : " + emp.map(EmployeeDto::getSalary).orElse(0.0)));



      employeeList.stream().collect(Collectors.groupingBy(EmployeeDto::getGender,Collectors.counting()
      ));

    }
}
