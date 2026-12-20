package com.workhub.entity;

import com.workhub.exception.ValidationException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department extends BaseEntity implements Validatable {

    private int departmentID;
    private String departmentName;
    private final List<Employee> employees = new ArrayList<>();

    public Department() {
    }

    public Department(int departmentID, String departmentName) throws ValidationException {
        this.departmentID = departmentID;
        setDepartmentName(departmentName);
    }


    public int getDepartmentID() {
        return departmentID;
    }

    public void setDepartmentID(int departmentID) {
        this.departmentID = departmentID;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) throws ValidationException {
        if (departmentName == null || departmentName.isBlank()) {
            throw new ValidationException("Department name is required");
        }
        this.departmentName = departmentName;
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }


    public void addEmployee(Employee employee) throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Employee is required");
        }
        if (employees.contains(employee)) {
            throw new ValidationException(employee.getFullName() + " is already in " + departmentName);
        }
        employees.add(employee);
    }

    public int headcount() {
        return employees.size();
    }

    @Override
    public void validate() throws ValidationException {
        if (departmentName == null || departmentName.isBlank()) {
            throw new ValidationException("Department name is required");
        }
    }

    @Override
    public int getId() {
        return departmentID;
    }

    @Override
    public String describe() {
        return "Department #" + departmentID + " " + departmentName + " (headcount " + headcount() + ")";
    }
}