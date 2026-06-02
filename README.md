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
