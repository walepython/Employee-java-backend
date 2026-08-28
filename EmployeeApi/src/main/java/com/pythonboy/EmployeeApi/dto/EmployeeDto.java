package com.pythonboy.EmployeeApi.dto;

public class EmployeeDto {

    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private int yearOfExperience;
    private int departId;

    public EmployeeDto() {
    }

    public EmployeeDto(String firstName, String lastName, int age,
                       String email, int yearOfExperience, int departId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.yearOfExperience = yearOfExperience;
        this.departId = departId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getYearOfExperience() {
        return yearOfExperience;
    }

    public void setYearOfExperience(int yearOfExperience) {
        this.yearOfExperience = yearOfExperience;
    }

    public int getDepartId() {
        return departId;
    }

    public void setDepartId(int departId) {
        this.departId = departId;
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", yearOfExperience=" + yearOfExperience +
                ", departId=" + departId +
                '}';
    }
}
