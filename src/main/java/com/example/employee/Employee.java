package com.example.employee;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int  salary;

    public Employee() {}

    public Employee(String name, int salary) {
        this.name   = name;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }
    public String getName(){
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public String getRole() {
        if (salary >= 500000) {
            return "部長";
        } else if (salary >= 350000) {
            return "管理職";
        } else {
            return "一般社員";
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
    
}
