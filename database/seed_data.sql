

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

USE WorkHubDB;

INSERT INTO LeaveRequest (EmployeeID, LeaveType, StartDate, EndDate, Status) VALUES
(6,  'Casual Leave', '2026-11-03', '2026-11-04', 'Approved'),
(7,  'Sick Leave',   '2026-11-10', '2026-11-12', 'Approved'),
(8,  'Annual Leave', '2026-12-21', '2026-12-31', 'Pending'),
(9,  'Casual Leave', '2026-11-18', '2026-11-18', 'Rejected'),
(10, 'Sick Leave',   '2026-10-05', '2026-10-07', 'Approved'),
(11, 'Annual Leave', '2026-12-15', '2026-12-19', 'Pending'),
(12, 'Casual Leave', '2026-11-25', '2026-11-26', 'Approved'),
(13, 'Sick Leave',   '2026-11-30', '2026-11-30', 'Approved'),
(14, 'Annual Leave', '2027-01-04', '2027-01-08', 'Pending'),
(15, 'Casual Leave', '2026-10-22', '2026-10-23', 'Rejected'),
(16, 'Sick Leave',   '2026-11-16', '2026-11-17', 'Approved'),
(17, 'Annual Leave', '2026-12-28', '2027-01-02', 'Pending'),
(18, 'Casual Leave', '2026-11-06', '2026-11-06', 'Approved'),
(19, 'Sick Leave',   '2026-12-01', '2026-12-02', 'Pending');

INSERT INTO PerformanceReview (EmployeeID, ReviewerID, ReviewDate, Rating, Comments) VALUES
(6,  2, '2026-06-30', 4, 'Strong communication and reliable with HR documentation.'),
(7,  1, '2026-06-30', 5, 'Excellent technical skills and takes ownership.'),
(8,  1, '2026-06-30', 4, 'Good progress, needs to improve time estimation.'),
(9,  3, '2026-06-30', 3, 'Meets expectations, can improve punctuality.'),
(10, 3, '2026-06-30', 4, 'Consistent output and good teamwork.'),
(11, 3, '2026-06-30', 5, 'Outstanding quality checks, zero defects this half.'),
(12, 4, '2026-06-30', 3, 'Accurate work, should take more initiative.'),
(13, 4, '2026-06-30', 2, 'Needs improvement in meeting deadlines.'),
(14, 5, '2026-06-30', 4, 'Handles dispatch schedules well.'),
(15, 5, '2026-06-30', 3, 'Average performance, training recommended.'),
(16, 3, '2026-06-30', 4, 'Dependable with equipment maintenance.'),
(17, 4, '2026-06-30', 5, 'Exceeded sales targets for two quarters.'),
(18, 4, '2026-06-30', 3, 'Improving steadily, good attitude.'),
(19, 5, '2026-06-30', 4, 'Good vendor coordination.');

INSERT INTO Timesheet (EmployeeID, WorkDate, HoursWorked, OvertimeHours)
WITH RECURSIVE d (n) AS (
    SELECT 0
    UNION ALL
    SELECT n + 1 FROM d WHERE n < 13
)
SELECT e.EmployeeID,
       DATE_ADD('2026-11-02', INTERVAL d.n DAY),
       8.00 + ((e.EmployeeID + d.n) % 3) * 0.5,
       IF((e.EmployeeID + d.n) % 4 = 0, 1.50, 0)
FROM Employee e
CROSS JOIN d
WHERE DAYOFWEEK(DATE_ADD('2026-11-02', INTERVAL d.n DAY)) NOT IN (1, 7);