package com.workhub.entity;

import com.workhub.exception.ValidationException;

import java.time.LocalDate;

public class LeaveRequest extends BaseEntity implements Validatable {

    public static final String PENDING = "Pending";
    public static final String APPROVED = "Approved";
    public static final String REJECTED = "Rejected";

    private int leaveID;
    private Employee employee;
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status = PENDING;

    public LeaveRequest() {
    }

    public LeaveRequest(int leaveID, Employee employee, String leaveType,
                        LocalDate startDate, LocalDate endDate) throws ValidationException {
        this.leaveID = leaveID;
        setEmployee(employee);
        setLeaveType(leaveType);
        setStartDate(startDate);
        setEndDate(endDate);
        this.status = PENDING;
    }


    public int getLeaveID() {
        return leaveID;
    }

    public void setLeaveID(int leaveID) {
        this.leaveID = leaveID;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Leave request must belong to an employee");
        }
        this.employee = employee;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(String leaveType) throws ValidationException {
        if (leaveType == null || leaveType.isBlank()) {
            throw new ValidationException("Leave type is required");
        }
        this.leaveType = leaveType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) throws ValidationException {
        if (startDate == null) {
            throw new ValidationException("Start date is required");
        }
        if (endDate != null && endDate.isBefore(startDate)) {
            throw new ValidationException("End date must not be before start date");
        }
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) throws ValidationException {
        if (endDate == null) {
            throw new ValidationException("End date is required");
        }
        if (startDate != null && endDate.isBefore(startDate)) {
            throw new ValidationException("End date must not be before start date");
        }
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public DateRange getPeriod() {
        return new DateRange(startDate, endDate);
    }

    public long calculateDays() {
        return getPeriod().days();
    }

    public void approve() throws ValidationException {
        if (!PENDING.equals(status)) {
            throw new ValidationException("Only a pending request can be approved (current status: " + status + ")");
        }
        status = APPROVED;
    }

    public void reject() throws ValidationException {
        if (!PENDING.equals(status)) {
            throw new ValidationException("Only a pending request can be rejected (current status: " + status + ")");
        }
        status = REJECTED;
    }

    @Override
    public void validate() throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Leave request must belong to an employee");
        }
        if (leaveType == null || leaveType.isBlank()) {
            throw new ValidationException("Leave type is required");
        }
        if (startDate == null || endDate == null) {
            throw new ValidationException("Start date and end date are required");
        }
        if (endDate.isBefore(startDate)) {
            throw new ValidationException("End date must not be before start date");
        }
    }

    @Override
    public int getId() {
        return leaveID;
    }

    @Override
    public String describe() {
        return "Leave #" + leaveID + " (" + leaveType + ") " + startDate + " to " + endDate
                + " [" + status + "]";
    }
}