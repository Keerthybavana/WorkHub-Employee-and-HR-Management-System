package com.workhub.entity;

import com.workhub.exception.ValidationException;

public class PayrollRecord extends BaseEntity implements Validatable {

    private static final double TOLERANCE = 0.005;

    private int payrollID;
    private Employee employee;
    private double grossPay;
    private double deductions;
    private double netPay;

    public PayrollRecord() {
    }

    public PayrollRecord(int payrollID, Employee employee, double grossPay,
                         double deductions, double netPay) throws ValidationException {
        this.payrollID = payrollID;
        setEmployee(employee);
        setGrossPay(grossPay);
        setDeductions(deductions);
        this.netPay = netPay;
        validate();
    }

    public int getPayrollID() {
        return payrollID;
    }

    public void setPayrollID(int payrollID) {
        this.payrollID = payrollID;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Payroll record must belong to an employee");
        }
        this.employee = employee;
    }

    public double getGrossPay() {
        return grossPay;
    }

    public void setGrossPay(double grossPay) throws ValidationException {
        if (grossPay < 0) {
            throw new ValidationException("Gross pay cannot be negative (got " + grossPay + ")");
        }
        this.grossPay = grossPay;
    }

    public double getDeductions() {
        return deductions;
    }

    public void setDeductions(double deductions) throws ValidationException {
        if (deductions < 0) {
            throw new ValidationException("Deductions cannot be negative (got " + deductions + ")");
        }
        this.deductions = deductions;
    }

    public double getNetPay() {
        return netPay;
    }

    public void setNetPay(double netPay) {
        this.netPay = netPay;
    }

    public double calculateNetPay() throws ValidationException {
        if (deductions > grossPay) {
            throw new ValidationException("Deductions cannot be more than gross pay");
        }
        netPay = grossPay - deductions;
        return netPay;
    }

    @Override
    public void validate() throws ValidationException {
        if (employee == null) {
            throw new ValidationException("Payroll record must belong to an employee");
        }
        if (grossPay < 0 || deductions < 0) {
            throw new ValidationException("Gross pay and deductions cannot be negative");
        }
        if (Math.abs(netPay - (grossPay - deductions)) > TOLERANCE) {
            throw new ValidationException("Net pay must equal gross pay minus deductions (expected "
                    + (grossPay - deductions) + ", got " + netPay + ")");
        }
    }

    @Override
    public int getId() {
        return payrollID;
    }

    @Override
    public String describe() {
        return "Payroll #" + payrollID + " " + (employee == null ? "?" : employee.getFullName())
                + ": gross " + grossPay + " - deductions " + deductions + " = net " + netPay;
    }
}