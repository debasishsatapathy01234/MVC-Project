# MVCproject1: Employee Management System

A Java web application to add and view employee details, built with HTML, JSP, Servlets and JDBC using the MVC pattern.

![Architecture diagram](MVCproject1_full_with_jsp.png)

## Features

- Add employee details through a web form
- View the list of employees

## Tech stack

- Java SE 25
- Servlets and JSP
- JDBC
- HTML
- Apache Tomcat 9.0
- Eclipse IDE (Dynamic Web Project)

## Project structure

| Layer | File | Role |
|---|---|---|
| View | `index.html` | Home page |
| View | `emp.html` | Employee entry form |
| View | `viewEmployee.jsp` | Displays employee details |
| Controller | `addempServlet.java` | Handles adding an employee |
| Controller | View employees servlet | Handles the employee list request |
| Model | `EmpBean.java` | Holds employee data |
| Model | `addEmpDao.java` | Inserts employee records |
| Model | `ViewEmpDAO.java` | Retrieves employee records |
| JDBC | `DBconnect.java` | Opens the database connection |
| JDBC | `DBinfo.java` | Database connection settings |

Java sources are in `src/main/java`.

## How it works

**Add employee:** `emp.html` → `addempServlet` → `EmpBean` + `addEmpDao` → `DBconnect` → Database

**View employees:** `index.html` → View servlet → `ViewEmpDAO` → `DBconnect` → Database, then `viewEmployee.jsp` displays the result

## Getting started

### Prerequisites

- JDK 25
- Apache Tomcat 9.0
- Eclipse IDE for Enterprise Java and Web Developers
- A database server and its JDBC driver JAR

### Setup

1. Clone the repository.
2. In Eclipse, choose **File → Import → Existing Projects into Workspace** and select the project folder.
3. Copy your JDBC driver JAR into `src/main/webapp/WEB-INF/lib`.
4. Create the employee table in your database, matching the queries in the DAO classes.
5. Update the URL, username and password in `DBinfo.java`.
6. Right-click the project and choose **Run As → Run on Server**, then select Tomcat 9.0.
7. Open `http://localhost:8080/MVCproject1/` (change the port or project name if yours differ).

## Author

**Debasish Satapathy**
