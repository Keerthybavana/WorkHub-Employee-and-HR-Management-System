package com.workhub.entity;

import com.workhub.exception.ValidationException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Employee extends BaseEntity implements Validatable {

    private int employeeID;
    private String firstName;
    private String lastName;
    private String email;
    private Employee manager;
    private double salary;
    private final List<LeaveRequest> leaveRequests = new ArrayList<>();

    public Employee() {
    }

    public Employee(int employeeID, String firstName, String lastName, String email,
                    Employee manager, double salary) throws ValidationException {
        this.employeeID = employeeID;
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        setManager(manager);
        setSalary(salary);
    }


    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) throws ValidationException {
        if (firstName == null || firstName.isBlank()) {
            throw new ValidationException("First name is required");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) throws ValidationException {
        if (lastName == null || lastName.isBlank()) {
            throw new ValidationException("Last name is required");
        }
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws ValidationException {
        if (email == null || !email.contains("@")) {
            throw new ValidationException("A valid email is required");
        }
        this.email = email;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) throws ValidationException {
        if (manager == this) {
            throw new ValidationException("An employee cannot be their own manager");
        }
        this.manager = manager;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) throws ValidationException {
        if (salary < 0) {
            throw new ValidationException("Salary must be non-negative (got " + salary + ")");
        }
        this.salary = salary;
    }

    public List<LeaveRequest> getLeaveRequests() {
        return Collections.unmodifiableList(leaveRequests);
    }


    public String getFullName() {
        return firstName + " " + lastName;
    }

    public List<Employee> getDirectReports() {
        return Collections.emptyList();
    }

    public String getRole() {
        return "Employee";
    }

    public boolean hasApprovedLeaveOverlapping(DateRange range, LeaveRequest ignore) {
        for (LeaveRequest existing : leaveRequests) {
            if (existing != ignore
                    && LeaveRequest.APPROVED.equals(existing.getStatus())
                    && existing.getPeriod().overlaps(range)) {
                return true;
            }
        }
        return false;
    }

    public void requestLeave(LeaveRequest leaveRequest) throws ValidationException {
        if (leaveRequest == null) {
            throw new ValidationException("Leave request is required");
        }
        if (leaveRequest.getEmployee() != this) {
            throw new ValidationException("This leave request belongs to a different employee");
        }
        leaveRequest.validate();
        if (hasApprovedLeaveOverlapping(leaveRequest.getPeriod(), leaveRequest)) {
            throw new ValidationException("Leave overlaps an already-approved leave");
        }
        if (!leaveRequests.contains(leaveRequest)) {
            leaveRequests.add(leaveRequest);
        }
    }

    @Override
    public void validate() throws ValidationException {
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()) {
            throw new ValidationException("First name and last name are required");
        }
        if (salary < 0) {
            throw new ValidationException("Salary must be non-negative");
        }
        if (manager == this) {
            throw new ValidationException("An employee cannot be their own manager");
        }
    }


    @Override
    public int getId() {
        return employeeID;
    }

    @Override
    public String describe() {
        return "Employee #" + employeeID + " " + getFullName() + " [" + getRole() + "]";
    }
}