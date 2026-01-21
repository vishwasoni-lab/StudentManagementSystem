## 📚 Student Management System

### 📌 Description

The **Student Management System** is a Spring Boot–based backend application designed to manage students and their related academic information efficiently.
It demonstrates real-world use of **Spring Boot, Spring Data JPA, REST APIs, and relational database relationships** such as One-to-One, One-to-Many, and Many-to-Many.

This project follows a **layered architecture** (Controller → Service → Repository) and is suitable for learning as well as production-level backend development.

---

## 🚀 Features

* Create, update, view, and delete student records
* Manage student profiles (One-to-One relationship)
* Manage courses assigned to students (One-to-Many relationship)
* Manage subjects enrolled by students (Many-to-Many relationship)
* RESTful APIs with proper request and response handling
* Database integration using JPA & Hibernate

---

## 🛠️ Tech Stack

* **Java**
* **Spring Boot**
* **Spring Data JPA (Hibernate)**
* **Gradle (Groovy)**
* **MySQL / H2 Database**
* **REST API**
* **IntelliJ IDEA**

---

## 🏗️ Project Architecture

```text
controller  →  service  →  repository  →  database
```

* **Controller**: Handles HTTP requests and responses
* **Service**: Contains business logic
* **Repository**: Communicates with the database using JPA
* **Entity & DTO**: Represents database tables and API data

---

## 🔗 Database Relationships

* **Student ↔ StudentProfile** → One-to-One
* **Student ↔ Course** → One-to-Many
* **Student ↔ Subject** → Many-to-Many

---

## ▶️ How to Run the Project

1. Clone the repository

   ```bash
   git clone <your-repo-url>
   ```
2. Open the project in **IntelliJ IDEA**
3. Configure database in `application.yml`
4. Run the main Spring Boot application
5. Access APIs using **Postman** or **Browser**

---

## 📂 .gitignore

This project uses **Gradle**, and unnecessary files are ignored to keep the repository clean.

---

## 🎯 Purpose of This Project

* To understand Spring Boot execution flow
* To practice JPA relationships
* To build production-ready REST APIs
* To improve backend development skills

---

## 👤 Author

**Vishwa Soni**
Backend Developer | Spring Boot Enthusiast

---

