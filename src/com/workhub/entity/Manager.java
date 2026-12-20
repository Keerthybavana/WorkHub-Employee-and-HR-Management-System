package com.workhub.entity;

import com.workhub.exception.ValidationException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Manager extends Employee {

    private final List<Employee> directReports = new ArrayList<>();

    public Manager() {
        super();
    }

    public Manager(int employeeID, String firstName, String lastName, String email,
                   Employee manager, double salary) throws ValidationException {
        super(employeeID, firstName, lastName, email, manager, salary);
    }

    public void addDirectReport(Employee employee) throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Employee is required");
        }
        if (employee == this) {
            throw new ValidationException("An employee cannot be their own manager");
        }
        employee.setManager(this);
        if (!directReports.contains(employee)) {
            directReports.add(employee);
        }
    }

    @Override
    public List<Employee> getDirectReports() {
        return Collections.unmodifiableList(directReports);
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    public void approveLeave(LeaveRequest leaveRequest) throws ValidationException {
        if (leaveRequest == null) {
            throw new ValidationException("Leave request is required");
        }
        Employee requester = leaveRequest.getEmployee();
        if (!directReports.contains(requester)) {
            throw new ValidationException(getFullName() + " is not the manager of " + requester.getFullName());
        }
        if (requester.hasApprovedLeaveOverlapping(leaveRequest.getPeriod(), leaveRequest)) {
            throw new ValidationException("Cannot approve: overlaps an already-approved leave");
        }
        leaveRequest.approve();
    }

    public PerformanceReview conductReview(Employee employee, int rating, String comments)
            throws ValidationException {
        if (employee == null || !directReports.contains(employee)) {
            throw new ValidationException("A manager can only review their own direct reports");
        }
        PerformanceReview review = new PerformanceReview(0, employee, this, rating, comments);
        review.submit();
        return review;
    }
}