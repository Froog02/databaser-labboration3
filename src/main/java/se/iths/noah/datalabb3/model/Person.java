package se.iths.noah.datalabb3.model;

import java.time.LocalDate;

public class Person {
    private Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;

    public Person(Integer id, String firstName, String lastName, LocalDate dob, Double income) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    

    @Override
    public String toString() {
        return id + ": " + firstName + " " + lastName + " " + dob + " " + income;
    }
}
