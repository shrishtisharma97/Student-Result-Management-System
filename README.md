# Student Result Management System 🎓

Hi! This is my **Student Result Management System**, a Java-based desktop application that I developed to practice Java programming, Swing GUI development and database connectivity using MySQL.

The main idea behind this project is to make student record and result management easier through a simple graphical interface.

## What can this application do?

Here are the features I've implemented so far:

- **Dashboard:** Shows total students, passed students, failed students and overall pass percentage.
- **Add Student:** Add a new student with name, roll number, email and course.
- **View Students:** See all the students registered in the system.
- **Edit Student:** Update student details whenever required.
- **Delete Student:** Remove a student record.
- **Manage Marks:** Add, update and delete marks for different subjects.
- **View Results:** Check subject-wise marks, percentages and final results.
- **Print Marksheet:** Generate and print a student's marksheet.

## Technologies I Used

- Java – Main programming language
- Java Swing – For designing the application interface
- MySQL – To store student and marks records
- JDBC – To connect Java with MySQL
- MySQL Connector/J – Database connectivity driver
- VS Code – Code editor
- Git & GitHub – Version control and project hosting

## How the Result Is Calculated

I have used a simple passing rule in this project:

- A student needs at least **33% in every subject** to pass.
- If the student scores below 33% in even one subject, the final result is **FAIL**.
- The application also calculates the overall percentage.

## Database Information

The project uses a MySQL database named:

`student_result_db`

It contains two main tables:

- `students` – Stores student information.
- `marks` – Stores subject-wise marks linked to students.

Update your MySQL username and password in `DatabaseConnection.java` before running the application.

## How to Run the Project

1. Download or clone this repository.
2. Open the project folder in VS Code.
3. Make sure Java and MySQL are installed.
4. Create the database `student_result_db` and set up the required tables.
5. Configure your database credentials in `DatabaseConnection.java`.
6. Make sure MySQL Connector/J is available in the project.
7. Run `Main.java`.

## 📸 Project Screenshots

### 1. Dashboard
![Dashboard](Screenshots/1-Dashboard.png)

### 2. Add Student
![Add Student](Screenshots/2-Add-student.png)

### 3. View Students
![View Students](Screenshots/3-View-students.png)

### 4. Edit Student
![Edit Student](Screenshots/4-Edit-student.png)

### 5. Delete Student
![Delete Student](Screenshots/5-Delete-student.png)

### 6. Manage Marks
![Manage Marks](Screenshots/6-Manage-marks.png)

### 7. Student Results
![Student Results](Screenshots/7-Student-result.png)

## Why I Built This Project

I built this project as part of my Java development learning journey. While working on it, I got practical experience with Java Swing, JDBC, MySQL queries, CRUD operations and connecting a desktop application to a database.

I'm still learning and improving my development skills, and this project is one of the steps in that journey.

## Created By

**Shrishti Sharma**

MCA Graduate | Aspiring Java Developer

GitHub: [@shrishtisharma97](https://github.com/shrishtisharma97)
