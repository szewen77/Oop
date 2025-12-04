/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopassignment;

/**
 *
 * @author
 */
import java.io.*;
import java.util.*;

public abstract class Employee {

    private String id;
    private String name;
    private String password;
    private int managerId = 0;
    private int staffId = 0;
    private double salary;

    public Employee(String name, String password, boolean isManager, double salary) {
        this.name = name;
        this.password = password;
        if (isManager) {
            String lastManagerId = Manager.getLastManagerId();
            if (lastManagerId == null) {
                managerId = 0;
            } else {
                managerId = Integer.parseInt(lastManagerId.substring(1));
            }
            this.id = "M" + String.format("%03d", managerId + 1);
        } else {
            String lastStaffId = Staff.getLastStaffId();
            if (lastStaffId == null) {
                managerId = 0;
            } else {
                staffId = Integer.parseInt(lastStaffId.substring(2));
            }
            this.id = "ST" + String.format("%03d", staffId + 1);
        }
        this.salary = salary;
    }

    public Employee(String id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public double getSalary(){
        return salary;
    }
    
    public void setSalary(double salary){
        this.salary = salary;
    }
    
    public abstract double calculateSalary();
}
