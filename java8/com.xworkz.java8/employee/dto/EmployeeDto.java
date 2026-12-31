package employee.dto;

import employee.constant.Gender;
import lombok.Data;

@Data
public class EmployeeDto {

    private  String firstName;
    private String lastName;
    private  int age;
    private Gender gender;
    private String department;
    private double salary;
    private int joiningYear;

    public EmployeeDto(String firstName, String lastName, int age, Gender gender, String department, double salary, int joiningYear) {
        this.firstName=firstName;
        this.lastName=lastName;
        this.age=age;
        this.gender=gender;
        this.department=department;
        this.salary=salary;
        this.joiningYear=joiningYear;


    }
}
