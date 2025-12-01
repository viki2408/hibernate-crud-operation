package org.example.entity;

import javax.persistence.*;

@Entity
//@Table(name = "emp")//to use particular table
public class Employee {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empid;
    private String firstname;
    private String lasttname;
    private String email;
    private double salary;

    // 🔹 Default constructor (required by Hibernate)
    public Employee() {
    }

    // 🔹 Parameterized constructor
    public Employee(String firstname, String lasttname, String email, double salary) {
        this.firstname = firstname;
        this.lasttname = lasttname;
        this.email = email;
        this.salary = salary;
    }

    // 🔹 Getters & Setters
    public int getEmpid() {
        return empid;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lasttname;
    }

    public void setLastname(String lasttname) {
        this.lasttname = lasttname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
