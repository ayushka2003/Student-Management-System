The Student Management System is a web-based application designed to manage student details, attendance, marks, and teacher-student interactions. It provides separate dashboards for students and teachers to ensure smooth academic data management. The system improves accuracy, reduces manual workload, and makes student tracking easier for educational institutes.

✨ Features

👨‍🏫 Teacher Features
Add new students
Update student details
Mark attendance
Add or modify marks
View student records


👨‍🎓 Student Features
Login to dashboard
View personal profile
Check attendance
Check marks/grades

🛠 Tech Stack

Backend: Java, Spring Boot, Hibernate, JPA
Frontend: JSP, HTML, CSS, Bootstrap
Database: MySQL
Tools: Eclipse/IntelliJ, MySQL Workbench, GitHub

## 🖼 Screenshots

**Login Page**  
![Login Page](screenshots/Login.png)

**Student Registration**
![Student Registration](screenshots/StudentRegistration.png)

**Student Dashboard**  
![Student Dashboard](screenshots/studDashboard.png)

**Marks Page**  
![Marks Page](screenshots/StudMarks.png)

**Teacher Registration**
![Teacher Registration](screenshots/TeacherRegistration.png)

**Teacher Dashboard**  
![Teacher Dashboard](screenshots/TeacherDashboard.png)

**Teacher Add Marks**  
![Teacher Dashboard Add Marks](screenshots/AddMarks.png)

**Teacher Assign Subject**  
![Teacher Dashboard Assign Subject](screenshots/AssignSubject.png)

**Attendance Page**  
![Teacher Attendence](screenshots/TeacherAttendenceAssign.png)




student-management-system/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── model/
│   │   │       └── StudentManagementSystemApplication.java
│   │   │
│   │   ├── resources/
│   │   │   └── application.properties
│   │   │
│   │   └── webapp/
│   │       ├── css/
│   │       │   ├── addmarks.css
│   │       │   └── style.css
│   │       │
│   │       ├── images/
│   │       │   ├── homeimg.webp
│   │       │   └── homestud.jpg
│   │       │
│   │       └── WEB-INF/views/
│   │           ├── addMarks.jsp
│   │           ├── assignSubject.jsp
│   │           ├── footer.jsp
│   │           ├── header.jsp
│   │           ├── index.jsp
│   │           ├── regitredStudent.jsp
│   │           ├── studentDashboard.jsp
│   │           ├── studentMarks.jsp
│   │           ├── studRegistration.jsp
│   │           └── teacherDashboard.jsp
│   │           └── teacherRegistration.jsp
│   │
│   └── test/
│
├── pom.xml
└── README.md

🚀 How to Run the Project
Backend (Spring Boot)

Import the project into Eclipse or IntelliJ
Configure application.properties with MySQL credentials
Create the database (tables will auto-generate if JPA ddl-auto=create/update is enabled)
Run the Spring Boot application

Frontend (JSP)
Place all JSP files in the webapp/WEB-INF/views folder
Start the Tomcat server
Open in browser:
http://localhost:8080/

📊 Database Tables

student
teacher
attendance
marks

✍️ Author
Ayushka Pawar
Java Developer | Spring Boot | Web Development

