# WorkHub - Employee & HR Management System

A console application for managing employees, departments, leave, timesheets,
performance reviews and payroll. Built in four sprints as a Java capstone project.

**Tech stack:** Java, MySQL 8 (database `WorkHubDB`), VS Code, Git/GitHub, Jira (project key WOR)

## Sprint status

| Sprint | Theme | Status | Tag |
|--------|-------|--------|-----|
| 1 | Database design and SQL | Done | `sprint-1` |
| 2 | Object-oriented programming (domain model) | Done | `sprint-2` |
| 3 | Data access and services | Planned | - |
| 4 | Final integration and console menu | Planned | - |

## Project structure

```
WorkHub/
├── src/com/workhub/
│   ├── entity/       Domain model: entity classes, interface, abstract class, value object
│   ├── dao/          Database access (Sprint 3)
│   ├── exception/    Custom exceptions (ValidationException)
│   ├── util/         Helper classes
│   └── main/         Console entry points (Main = Sprint 2 domain demo)
├── tests/            Tests
├── schema.sql        Sprint 1: table definitions for WorkHubDB
├── seed_data.sql     Sprint 1: sample data
└── README.md
```

## Sprint 1 - Database

Six tables in MySQL: Employee, Department, Plant, LeaveRequest, Timesheet,
PerformanceReview. Created with `schema.sql` and loaded with `seed_data.sql`
(10+ rows per table, 250 rows in Timesheet).

## Sprint 2 - Domain model (OOP)

Entity classes have private fields, default and parameterised constructors,
getters and setters. They contain no database code.

### Class hierarchy

```
BaseEntity (abstract)            implements Validatable (interface)
├── Employee
│   └── Manager                  (extends Employee)
├── Department
├── LeaveRequest
├── Timesheet
├── PerformanceReview
└── PayrollRecord

DateRange                        immutable record (value object)
ValidationException              thrown when a business rule is broken
```

### OOP concepts demonstrated

- **Encapsulation:** private fields, validation inside setters
- **Inheritance:** `Manager extends Employee`; all entities extend `BaseEntity`
- **Abstract class and interface:** `BaseEntity`, `Validatable`
- **Runtime polymorphism:** a `List<BaseEntity>` is looped over and each object's own `describe()` runs, with no type checks
- **Composition:** `LeaveRequest` has an `Employee`, `Department` has a list of `Employee`
- **Immutable value type:** `DateRange` (a Java record)

### Business rules

| Class | Rule |
|-------|------|
| Employee | Cannot be their own manager; salary must be non-negative |
| LeaveRequest | End date must not be before start date; cannot overlap an already-approved leave |
| Timesheet | Hours worked cannot exceed 24 in a single day |
| PerformanceReview | Rating must be between 1 and 5 inclusive |
| PayrollRecord | Net pay must equal gross pay minus deductions |

## How to run the Sprint 2 demo

From the project root:

```
javac -d out -sourcepath src src/com/workhub/main/Main.java
java -cp out com.workhub.main.Main
```

The demo creates objects, shows polymorphism and deliberately breaks each
business rule to show the error messages. It does not use a database.

## Git workflow

- One commit per step of each sprint, with the task ID in the message (e.g. `S2-T1: ...`)
- Each sprint ends with a review and a tag: `sprint-1`, `sprint-2`