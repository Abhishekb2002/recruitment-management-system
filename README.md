 # 🚀 Recruitment Management System (Spring Boot)

---

## 📌 Project Overview

The **Recruitment Management System** is a backend REST API built using **Spring Boot** that helps manage the complete recruitment workflow such as:

- Job Posting  
- Candidate Applications  
- Interview Scheduling  
- Interview Feedback  
- Validation & Exception Handling  

This project follows **layered architecture (Controller → Service → Repository)** and uses **DTOs + Global Exception Handling** for clean and professional API design.

---

## 🏗️ Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 / MySQL Database
- Maven
- Lombok
- Bean Validation (Jakarta Validation)
- Swagger (API Documentation)

---

## 📂 Project Structure
com.RMS.JobApplication
│
├── controller
├── service
│ ├── impl
├── repository
├── model
├── payload (DTOs + ApiResponse)
├── exception
├── config (Swagger Config)



---

## 🔥 Features

### 👨‍💼 Job Module
- Create Job
- Get All Jobs
- Get Job by ID
- Update Job
- Delete Job

### 👤 Application Module
- Apply for Job
- Track Application Status

### 🎤 Interview Module
- Schedule Interview
- Get Interview Details
- Update Interview
- Delete Interview

### 📝 Interview Feedback Module
- Add Feedback
- View Feedback
- Update Feedback
- Delete Feedback

---

## ⚙️ API Response Format

### ✔ Success Response

```json
{
  "message": "Job created successfully",
  "status": 201,
  "data": {
    "id": 1,
    "title": "Java Developer",
    "location": "Pune"
  }
}
❌ Error Response
{
  "message": "Resource not found",
  "status": 404,
  "data": null
}

📡 Sample API Endpoints
🔹 Job APIs
POST   /api/jobs
GET    /api/jobs
GET    /api/jobs/{id}
PUT    /api/jobs/{id}
DELETE /api/jobs/{id}
🔹 Interview APIs
POST   /api/interviews
GET    /api/interviews
GET    /api/interviews/{id}
PUT    /api/interviews/{id}
DELETE /api/interviews/{id}
🔹 Interview Feedback APIs
POST   /api/interview-feedbacks
GET    /api/interview-feedbacks
GET    /api/interview-feedbacks/{id}
PUT    /api/interview-feedbacks/{id}
DELETE /api/interview-feedbacks/{id}
🧪 Validation Example
@NotBlank(message = "Job title is required")
private String title;

@NotNull(message = "Salary is required")
private Double salary;
⚠️ Exception Handling

Global Exception Handling is implemented using:

ResourceNotFoundException
DuplicateResourceException
InvalidRequestException
Global Exception Handler
📘 Swagger UI

After running the project:

http://localhost:8080/swagger-ui/index.html
🚀 How to Run Project
1. Clone Repository
git clone https://github.com/your-username/recruitment-management-system.git
2. Build Project
mvn clean install
3. Run Application
mvn spring-boot:run
📌 Key Learning
REST API Development
DTO vs Entity Design
Validation using Hibernate Validator
Global Exception Handling
Layered Architecture
Swagger API Documentation
👨‍💻 Author

Abhishek Bhosale
Java Backend Developer
Spring Boot | Microservices | REST APIs
