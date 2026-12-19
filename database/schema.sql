DROP DATABASE IF EXISTS WorkHubDB;
CREATE DATABASE WorkHubDB;
USE WorkHubDB;

CREATE TABLE Plant (
    PlantID    INT AUTO_INCREMENT PRIMARY KEY,
    PlantName  VARCHAR(100) NOT NULL,
    City       VARCHAR(50)  NOT NULL
);

CREATE TABLE Department (
    DepartmentID    INT AUTO_INCREMENT PRIMARY KEY,
    DepartmentName  VARCHAR(100) NOT NULL,
    PlantID         INT,
    FOREIGN KEY (PlantID) REFERENCES Plant(PlantID)
);

CREATE TABLE Employee (
    EmployeeID    INT AUTO_INCREMENT PRIMARY KEY,
    FirstName     VARCHAR(50)  NOT NULL,
    LastName      VARCHAR(50)  NOT NULL,
    Email         VARCHAR(100) NOT NULL UNIQUE,
    DepartmentID  INT,
    ManagerID     INT,
    HireDate      DATE NOT NULL,
    Salary        DECIMAL(12,2) CHECK (Salary >= 0),
    FOREIGN KEY (DepartmentID) REFERENCES Department(DepartmentID),
    FOREIGN KEY (ManagerID)    REFERENCES Employee(EmployeeID)
);

CREATE TABLE LeaveRequest (
    LeaveID     INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID  INT NOT NULL,
    LeaveType   VARCHAR(30) NOT NULL,
    StartDate   DATE NOT NULL,
    EndDate     DATE NOT NULL,
    Status      VARCHAR(20) DEFAULT 'Pending',
    FOREIGN KEY (EmployeeID) REFERENCES Employee(EmployeeID)
);

CREATE TABLE Timesheet (
    TimesheetID    INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID     INT NOT NULL,
    WorkDate       DATE NOT NULL,
    HoursWorked    DECIMAL(4,2) CHECK (HoursWorked >= 0),
    OvertimeHours  DECIMAL(4,2) DEFAULT 0,
    FOREIGN KEY (EmployeeID) REFERENCES Employee(EmployeeID)
);

CREATE TABLE PerformanceReview (
    ReviewID    INT AUTO_INCREMENT PRIMARY KEY,
    EmployeeID  INT NOT NULL,
    ReviewerID  INT,
    ReviewDate  DATE NOT NULL,
    Rating      INT CHECK (Rating BETWEEN 1 AND 5),
    Comments    VARCHAR(500),
    FOREIGN KEY (EmployeeID) REFERENCES Employee(EmployeeID),
    FOREIGN KEY (ReviewerID) REFERENCES Employee(EmployeeID)
);