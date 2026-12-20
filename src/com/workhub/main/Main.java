package com.workhub.main;

import com.workhub.entity.BaseEntity;
import com.workhub.entity.Department;
import com.workhub.entity.DateRange;
import com.workhub.entity.Employee;
import com.workhub.entity.LeaveRequest;
import com.workhub.entity.Manager;
import com.workhub.entity.PayrollRecord;
import com.workhub.entity.PerformanceReview;
import com.workhub.entity.Timesheet;
import com.workhub.entity.Validatable;
import com.workhub.exception.ValidationException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private interface Action {
        void run() throws Exception;
    }

    public static void main(String[] args) {
        try {
            runDemo();
        } catch (ValidationException e) {
            System.out.println("Unexpected rule violation in the demo setup: " + e.getMessage());
        }
    }

    private static void runDemo() throws ValidationException {
        header("1. Creating objects (constructors, composition)");

        Manager asha = new Manager(1, "Asha", "Rao", "asha.rao@workhub.com", null, 90000);
        Employee ravi = new Employee(2, "Ravi", "Kumar", "ravi.kumar@workhub.com", asha, 50000);
        Employee meena = new Employee(3, "Meena", "Iyer", "meena.iyer@workhub.com", asha, 55000);
        asha.addDirectReport(ravi);
        asha.addDirectReport(meena);

        Department it = new Department(10, "IT");
        it.addEmployee(asha);
        it.addEmployee(ravi);
        it.addEmployee(meena);

        Employee temp = new Employee();
        temp.setEmployeeID(4);
        temp.setFirstName("Temp");
        temp.setLastName("Worker");
        temp.setEmail("temp.worker@workhub.com");
        temp.setSalary(30000);

        System.out.println(asha.describe());
        System.out.println(ravi.describe() + " -> reports to " + ravi.getManager().getFullName());
        System.out.println(temp.describe() + "  (built with default constructor + setters)");
        System.out.println(it.describe());

        header("2. Calling domain methods");

        LeaveRequest annual = new LeaveRequest(100, ravi, "Annual",
                LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 14));
        ravi.requestLeave(annual);
        System.out.println(annual.describe() + " -> " + annual.calculateDays() + " days");
        asha.approveLeave(annual);
        System.out.println("After manager approval: " + annual.describe());

        PerformanceReview review = asha.conductReview(ravi, 4, "Delivers on time");
        System.out.println(review.describe());

        Timesheet timesheet = new Timesheet(200, ravi, LocalDate.of(2026, 12, 18), 8, 1);
        timesheet.validateHours();
        System.out.println(timesheet.describe());

        PayrollRecord payroll = new PayrollRecord(300, ravi, 50000, 5000, 45000);
        System.out.println(payroll.describe());

        PayrollRecord computed = new PayrollRecord();
        computed.setPayrollID(301);
        computed.setEmployee(meena);
        computed.setGrossPay(55000);
        computed.setDeductions(5500);
        computed.calculateNetPay();
        computed.validate();
        System.out.println(computed.describe() + "  (net pay calculated by calculateNetPay())");

        DateRange range = new DateRange(LocalDate.of(2027, 1, 1), LocalDate.of(2027, 1, 31));
        System.out.println("Immutable DateRange " + range + " has " + range.days() + " days, overlaps annual leave: "
                + range.overlaps(annual.getPeriod()));

        header("3. Runtime polymorphism (no type checks in the loop)");

        List<Employee> staff = new ArrayList<>();
        staff.add(asha);
        staff.add(ravi);
        staff.add(meena);
        for (Employee e : staff) {
            System.out.println(e.getFullName() + " | role: " + e.getRole()
                    + " | direct reports: " + e.getDirectReports().size());
        }

        System.out.println();
        List<BaseEntity> everything = new ArrayList<>();
        everything.add(asha);
        everything.add(ravi);
        everything.add(it);
        everything.add(annual);
        everything.add(review);
        everything.add(timesheet);
        everything.add(payroll);
        for (BaseEntity entity : everything) {
            System.out.println("id " + entity.getId() + " -> " + entity.describe());
        }

        System.out.println();
        List<Validatable> checkable = List.of(asha, ravi, it, annual, review, timesheet, payroll);
        for (Validatable v : checkable) {
            v.validate();
        }
        System.out.println("validate() passed on all " + checkable.size() + " objects through the Validatable interface");

        header("4. Business rule violations (each one must be rejected)");

        LeaveRequest overlapping = new LeaveRequest(102, ravi, "Casual",
                LocalDate.of(2027, 1, 12), LocalDate.of(2027, 1, 16));
        LeaveRequest meenaLeave = new LeaveRequest(103, meena, "Sick",
                LocalDate.of(2027, 2, 1), LocalDate.of(2027, 2, 2));
        meena.requestLeave(meenaLeave);
        Manager vikram = new Manager(5, "Vikram", "Shah", "vikram.shah@workhub.com", null, 80000);

        expectViolation("Employee as their own manager", () -> ravi.setManager(ravi));
        expectViolation("Negative salary", () -> ravi.setSalary(-100));
        expectViolation("Leave end date before start date", () -> new LeaveRequest(101, meena, "Sick",
                LocalDate.of(2027, 2, 10), LocalDate.of(2027, 2, 5)));
        expectViolation("Leave overlapping an approved leave", () -> ravi.requestLeave(overlapping));
        expectViolation("Approving a leave that is already approved", annual::approve);
        expectViolation("Manager approving leave of someone else's report", () -> vikram.approveLeave(meenaLeave));
        expectViolation("More than 24 hours in one day", () -> new Timesheet(201, ravi,
                LocalDate.of(2026, 12, 19), 25, 0));
        expectViolation("Performance rating outside 1 to 5", () -> asha.conductReview(meena, 6, "Too high"));
        expectViolation("Net pay different from gross minus deductions", () -> new PayrollRecord(302, ravi,
                50000, 5000, 46000));

        header("Demo finished");
    }

    private static void expectViolation(String rule, Action action) {
        try {
            action.run();
            System.out.println("  [NOT ENFORCED] " + rule + " -> no error was thrown!");
        } catch (ValidationException e) {
            System.out.println("  [REJECTED] " + rule + " -> " + e.getMessage());
        } catch (Exception e) {
            System.out.println("  [ERROR] " + rule + " -> " + e);
        }
    }

    private static void header(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}