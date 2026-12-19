CREATE DATABASE IF NOT EXISTS WorkHubDB;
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

USE WorkHubDB;

INSERT INTO Plant (PlantName, City) VALUES
('Chennai Manufacturing Plant', 'Chennai'),
('Coimbatore Textile Plant', 'Coimbatore'),
('Bengaluru Electronics Plant', 'Bengaluru'),
('Hyderabad Pharma Plant', 'Hyderabad'),
('Pune Auto Plant', 'Pune'),
('Mumbai Packaging Plant', 'Mumbai'),
('Kochi Marine Plant', 'Kochi'),
('Ahmedabad Chemical Plant', 'Ahmedabad'),
('Delhi Assembly Plant', 'Delhi'),
('Kolkata Steel Plant', 'Kolkata');

INSERT INTO Department (DepartmentName, PlantID) VALUES
('Human Resources', 1),
('Finance', 1),
('Information Technology', 3),
('Production', 5),
('Quality Control', 4),
('Logistics', 6),
('Maintenance', 2),
('Sales', 9),
('Procurement', 7),
('Safety', 10);

INSERT INTO Employee (FirstName, LastName, Email, DepartmentID, ManagerID, HireDate, Salary) VALUES
('Arun',    'Kumar',   'arun.kumar@workhub.com',    3, NULL, '2018-03-12', 95000.00),
('Meena',   'Iyer',    'meena.iyer@workhub.com',    1, NULL, '2017-07-01', 92000.00),
('Rahul',   'Menon',   'rahul.menon@workhub.com',   4, NULL, '2016-11-20', 98000.00),
('Priya',   'Nair',    'priya.nair@workhub.com',    2, NULL, '2019-01-15', 90000.00),
('Suresh',  'Reddy',   'suresh.reddy@workhub.com',  6, NULL, '2018-09-05', 88000.00),
('Divya',   'Sharma',  'divya.sharma@workhub.com',  1, 2, '2021-02-10', 45000.00),
('Karthik', 'Rao',     'karthik.rao@workhub.com',   3, 1, '2020-06-18', 62000.00),
('Anjali',  'Pillai',  'anjali.pillai@workhub.com', 3, 1, '2022-04-25', 58000.00),
('Vikram',  'Singh',   'vikram.singh@workhub.com',  4, 3, '2019-08-14', 52000.00),
('Sneha',   'Joshi',   'sneha.joshi@workhub.com',   4, 3, '2021-11-03', 48000.00),
('Manoj',   'Das',     'manoj.das@workhub.com',     5, 3, '2020-01-27', 50000.00),
('Lakshmi', 'Bose',    'lakshmi.bose@workhub.com',  2, 4, '2022-07-11', 55000.00),
('Naveen',  'Gupta',   'naveen.gupta@workhub.com',  2, 4, '2023-03-06', 47000.00),
('Pooja',   'Verma',   'pooja.verma@workhub.com',   6, 5, '2021-09-20', 43000.00),
('Rohit',   'Patel',   'rohit.patel@workhub.com',   6, 5, '2022-12-01', 41000.00),
('Deepa',   'Krishnan','deepa.krishnan@workhub.com',7, 3, '2020-10-09', 46000.00),
('Imran',   'Khan',    'imran.khan@workhub.com',    8, 4, '2019-05-22', 57000.00),
('Swathi',  'Menon',   'swathi.menon@workhub.com',  8, 4, '2023-01-16', 44000.00),
('Gokul',   'Raj',     'gokul.raj@workhub.com',     9, 5, '2021-06-30', 49000.00),
('Nisha',   'Thomas',  'nisha.thomas@workhub.com',  9, 5, '2022-02-14', 51000.00),
('Hari',    'Prasad',  'hari.prasad@workhub.com',   10, 3, '2020-04-08', 53000.00),
('Revathi', 'Sundar',  'revathi.sundar@workhub.com',10, 3, '2023-05-19', 42000.00),
('Ajay',    'Chopra',  'ajay.chopra@workhub.com',   5, 3, '2021-03-23', 54000.00),
('Keerthi', 'Mohan',   'keerthi.mohan@workhub.com', 7, 3, '2022-09-12', 45500.00),
('Faisal',  'Ahmed',   'faisal.ahmed@workhub.com',  1, 2, '2023-08-07', 40000.00);