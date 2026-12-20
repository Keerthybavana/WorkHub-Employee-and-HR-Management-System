package com.workhub.entity;

import com.workhub.exception.ValidationException;

import java.time.LocalDate;


public class Timesheet extends BaseEntity implements Validatable {

    private static final double MAX_HOURS_PER_DAY = 24.0;

    private int timesheetID;
    private Employee employee;
    private LocalDate workDate;
    private double hoursWorked;
    private double overtimeHours;

    public Timesheet() {
    }

    public Timesheet(int timesheetID, Employee employee, LocalDate workDate,
                     double hoursWorked, double overtimeHours) throws ValidationException {
        this.timesheetID = timesheetID;
        setEmployee(employee);
        setWorkDate(workDate);
        setHoursWorked(hoursWorked);
        setOvertimeHours(overtimeHours);
    }


    public int getTimesheetID() {
        return timesheetID;
    }

    public void setTimesheetID(int timesheetID) {
        this.timesheetID = timesheetID;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Timesheet must belong to an employee");
        }
        this.employee = employee;
    }

    public LocalDate getWorkDate() {
        return workDate;
    }

    public void setWorkDate(LocalDate workDate) throws ValidationException {
        if (workDate == null) {
            throw new ValidationException("Work date is required");
        }
        this.workDate = workDate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) throws ValidationException {
        if (hoursWorked < 0 || hoursWorked > MAX_HOURS_PER_DAY) {
            throw new ValidationException("Hours worked must be between 0 and 24 (got " + hoursWorked + ")");
        }
        this.hoursWorked = hoursWorked;
    }

    public double getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(double overtimeHours) throws ValidationException {
        if (overtimeHours < 0) {
            throw new ValidationException("Overtime hours cannot be negative (got " + overtimeHours + ")");
        }
        this.overtimeHours = overtimeHours;
    }

    public void validateHours() throws ValidationException {
        if (hoursWorked < 0 || hoursWorked > MAX_HOURS_PER_DAY) {
            throw new ValidationException("Hours worked cannot exceed 24 in a single day (got " + hoursWorked + ")");
        }
        if (overtimeHours < 0) {
            throw new ValidationException("Overtime hours cannot be negative (got " + overtimeHours + ")");
        }
        if (overtimeHours > hoursWorked) {
            throw new ValidationException("Overtime hours cannot be more than hours worked");
        }
    }

    @Override
    public void validate() throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Timesheet must belong to an employee");
        }
        if (workDate == null) {
            throw new ValidationException("Work date is required");
        }
        validateHours();
    }

    @Override
    public int getId() {
        return timesheetID;
    }

    @Override
    public String describe() {
        return "Timesheet #" + timesheetID + " " + (employee == null ? "?" : employee.getFullName())
                + " on " + workDate + ": " + hoursWorked + "h (overtime " + overtimeHours + "h)";
    }
}