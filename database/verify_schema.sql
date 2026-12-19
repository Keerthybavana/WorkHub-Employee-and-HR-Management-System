
USE WorkHubDB;


-- VALID: new email, accepted
INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, ManagerID, HireDate, Salary)
VALUES ('Verify', 'User', 'verify.user@workhub.com', 1, 2, '2026-12-01', 40000.00);

-- INVALID: same email again, rejected (Error 1062 Duplicate entry)
INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, ManagerID, HireDate, Salary)
VALUES ('Verify', 'Duplicate', 'verify.user@workhub.com', 1, 2, '2026-12-01', 40000.00);

-- 2a. Employee.Salary >= 0
-- VALID: salary 0 is allowed
INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, ManagerID, HireDate, Salary)
VALUES ('Verify', 'ZeroSalary', 'verify.zero@workhub.com', 1, 2, '2026-12-01', 0);

-- INVALID: negative salary, rejected (Error 3819 check constraint violated)
INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, ManagerID, HireDate, Salary)
VALUES ('Verify', 'NegSalary', 'verify.neg@workhub.com', 1, 2, '2026-12-01', -500.00);

-- 2b. Timesheet.HoursWorked >= 0
-- VALID
INSERT INTO Timesheet (EmployeeID, WorkDate, HoursWorked, OvertimeHours)
VALUES (6, '2026-12-01', 8.00, 1.00);

-- INVALID: negative hours, rejected (Error 3819)
INSERT INTO Timesheet (EmployeeID, WorkDate, HoursWorked, OvertimeHours)
VALUES (6, '2026-12-02', -2.00, 0);

-- 2c. PerformanceReview.Rating BETWEEN 1 AND 5
-- VALID
INSERT INTO PerformanceReview (EmployeeID, ReviewerID, ReviewDate, Rating, Comments)
VALUES (6, 2, '2026-12-01', 5, 'Verify: valid rating');

-- INVALID: rating 9, rejected (Error 3819)
INSERT INTO PerformanceReview (EmployeeID, ReviewerID, ReviewDate, Rating, Comments)
VALUES (6, 2, '2026-12-01', 9, 'Verify: invalid rating');

-- 3a. LeaveRequest.Status defaults to 'Pending'
-- VALID: Status left out, so MySQL fills in 'Pending'
INSERT INTO LeaveRequest (EmployeeID, LeaveType, StartDate, EndDate)
VALUES (6, 'VerifyTest', '2026-12-10', '2026-12-11');

-- Confirm the default was applied (expect Pending)
SELECT LeaveID, LeaveType, Status FROM LeaveRequest WHERE LeaveType = 'VerifyTest';

-- 3b. Timesheet.OvertimeHours defaults to 0
-- VALID: OvertimeHours left out, so MySQL fills in 0
INSERT INTO Timesheet (EmployeeID, WorkDate, HoursWorked)
VALUES (7, '2026-12-01', 8.00);

SELECT TimesheetID, EmployeeID, WorkDate, OvertimeHours
FROM Timesheet WHERE EmployeeID = 7 AND WorkDate = '2026-12-01';

INSERT INTO LeaveRequest (EmployeeID, LeaveType, StartDate, EndDate, Status)
VALUES (6, 'VerifyTest', '2026-12-12', '2026-12-13', 'Approved');
SELECT LeaveID, Status FROM LeaveRequest WHERE LeaveType = 'VerifyTest';

-- 4a. LeaveRequest.EmployeeID -> Employee
-- INVALID: employee 999 does not exist (Error 1452)
INSERT INTO LeaveRequest (EmployeeID, LeaveType, StartDate, EndDate)
VALUES (999, 'VerifyFail', '2026-12-10', '2026-12-11');

-- 4b. Timesheet.EmployeeID -> Employee
-- INVALID (Error 1452)
INSERT INTO Timesheet (EmployeeID, WorkDate, HoursWorked)
VALUES (999, '2026-12-03', 8.00);

-- 4c. PerformanceReview.EmployeeID and ReviewerID -> Employee
-- INVALID: employee does not exist (Error 1452)
INSERT INTO PerformanceReview (EmployeeID, ReviewerID, ReviewDate, Rating, Comments)
VALUES (999, 2, '2026-12-01', 4, 'Verify: bad employee');
-- INVALID: reviewer does not exist (Error 1452)
INSERT INTO PerformanceReview (EmployeeID, ReviewerID, ReviewDate, Rating, Comments)
VALUES (6, 999, '2026-12-01', 4, 'Verify: bad reviewer');

-- 4d. Employee.DepartmentID -> Department, ManagerID -> Employee
-- INVALID: department 999 does not exist (Error 1452)
INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, ManagerID, HireDate, Salary)
VALUES ('Verify', 'BadDept', 'verify.baddept@workhub.com', 999, 2, '2026-12-01', 40000.00);
-- INVALID: manager 999 does not exist (Error 1452)
INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, ManagerID, HireDate, Salary)
VALUES ('Verify', 'BadManager', 'verify.badmgr@workhub.com', 1, 999, '2026-12-01', 40000.00);

-- 4e. Department.PlantID -> Plant
-- VALID
INSERT INTO Department (DepartmentName, PlantID) VALUES ('Verify Dept', 1);
-- INVALID: plant 999 does not exist (Error 1452)
INSERT INTO Department (DepartmentName, PlantID) VALUES ('Verify Bad Dept', 999);

DELETE FROM PerformanceReview WHERE Comments = 'Verify: valid rating';
DELETE FROM LeaveRequest      WHERE LeaveType = 'VerifyTest';
DELETE FROM Timesheet         WHERE WorkDate = '2026-12-01' AND EmployeeID IN (6, 7);
DELETE FROM Employee          WHERE Email LIKE 'verify.%@workhub.com';
DELETE FROM Department        WHERE DepartmentName = 'Verify Dept';

SELECT
  (SELECT COUNT(*) FROM Employee)          AS Employees,
  (SELECT COUNT(*) FROM Department)        AS Departments,
  (SELECT COUNT(*) FROM LeaveRequest)      AS LeaveRequests,
  (SELECT COUNT(*) FROM Timesheet)         AS Timesheets,
  (SELECT COUNT(*) FROM PerformanceReview) AS Reviews;