# 🏥 Clinic Appointment System
A backend REST API application built using **Spring Boot**, **Spring Security**, **JWT Authentication**, and **MySQL**. This system allows secure management of doctors, patients, and appointments with role-based access control.

## 🚀 Features
* User Registration & Login
* JWT Authentication
* Role-Based Authorization (ADMIN, DOCTOR, PATIENT)
* Doctor Management (CRUD)
* Patient Management (CRUD)
* Appointment Management (CRUD)
* Global Exception Handling
* Request Validation
* Swagger API Documentation
* MySQL Database Integration
  
## 🛠️ Technologies Used
* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* Hibernate
* MySQL
* JWT (JSON Web Token)
* ModelMapper
* Maven
* Swagger / OpenAPI
* Postman

## 📂 Project Structure
src
 ├── Controller
 ├── Service
 ├── Repository
 ├── Entity
 ├── DTO
 ├── Config
 ├── Security
 ├── Exception
 └── resources

## 🔐 Authentication
The project uses JWT Authentication.
After login, include the token in every protected request:

Authorization: Bearer YOUR_JWT_TOKEN

## 📌 Available APIs
### User APIs
* Register User
* Login User

### Doctor APIs
* Add Doctor
* Get All Doctors
* Get Doctor By ID
* Update Doctor
* Delete Doctor

### Patient APIs
* Add Patient
* Get All Patients
* Get Patient By ID
* Update Patient
* Delete Patient

### Appointment APIs
* Add Appointment
* Get All Appointments
* Get Appointment By ID
* Update Appointment
* Delete Appointment

## 📖 Swagger
After running the application:
http://localhost:8080/swagger-ui/index.html

## 🗄️ Database
Database: MySQL
Update the following properties in `application.properties`:
* spring.datasource.url
* spring.datasource.username
* spring.datasource.password

## ▶️ Run the Project
1. Clone the repository.
2. Open in Eclipse or IntelliJ IDEA.
3. Configure MySQL.
4. Run the Spring Boot application.
5. Open Swagger UI.
6. Test APIs.

## 📈 Future Enhancements
* Email Notifications
* Online Payment Integration
* Doctor Availability Management
* Patient Medical History
* File Upload
* Docker Deployment
* Cloud Deployment (AWS/Render)

---

## 👩‍💻 Developed By

**Pariceema Macwan**

Java Backend Developer (Fresher)
