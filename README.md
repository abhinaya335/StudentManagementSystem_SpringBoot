🎓 Student Management System (Spring Boot + MySQL)

A clean and simple Student Management System built with Spring Boot — perfect for a fresher-level mini project or resume showcase.

🚀 Features

✅ Add, view, update, and delete students
✅ Manage subject-wise marks and total scores
✅ Record and view attendance
✅ Search students by name or course
✅ Input validation & global exception handling

🧩 Tech Stack

Backend: Spring Boot, Spring Data JPA, Hibernate

Database: MySQL

Validation: Jakarta Validation

Build Tool: Maven

Language: Java 21

📁 Project Structure
com.abhi.sms
 ├── controller/
 │    ├── StudentController.java
 │    ├── MarksController.java
 │    └── AttendanceController.java
 ├── entity/
 │    ├── Student.java
 │    ├── Marks.java
 │    └── Attendance.java
 ├── repository/
 │    ├── StudentRepository.java
 │    ├── MarksRepository.java
 │    └── AttendanceRepository.java
 ├── service/
 │    ├── StudentService.java
 │    ├── MarksService.java
 │    └── AttendanceService.java
 ├── exception/
 │    └── GlobalExceptionHandler.java
 └── StudentManagementSystemApplication.java

⚙️ How to Run

Create a MySQL database named studentdatabase

Update application.properties with your credentials

Run the Spring Boot app (StudentManagementSystemApplication)

Test using Postman or any REST client

🧪 API Endpoints (Examples)
👩‍🎓 Student APIs
Method	Endpoint	Description
POST	/students	Add a new student
GET	/students	View all students
GET	/students/{id}	Get student by ID
PUT	/students/{id}	Update student
DELETE	/students/{id}	Delete student
🧮 Marks APIs
Method	Endpoint	Description
POST	/marks/add	Add marks for a student
GET	/marks	View all marks
GET	/marks/student/{id}	Get marks by student ID
📅 Attendance APIs
Method	Endpoint	Description
POST	/attendance/mark	Mark attendance
GET	/attendance	View all attendance
GET	/attendance/student/{id}	View attendance by student
💡 Highlights

Clean layered architecture (Controller → Service → Repository → Entity)

Follows best practices with dependency injection

Validation and error handling included

Easy to extend for future features

🧠 Ideal For

Java/Spring Boot beginners

College projects / mini projects

Resume portfolio demonstration