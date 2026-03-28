<h1 align="center">🚀 Student Management REST API</h1>

<p align="center">
  <b>Spring Boot Backend Project with CRUD + External API Integration</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange"/>
  <img src="https://img.shields.io/badge/SpringBoot-3.2-green"/>
  <img src="https://img.shields.io/badge/Database-H2%20%2F%20MySQL-blue"/>
  <img src="https://img.shields.io/badge/API-REST-yellow"/>
  <img src="https://img.shields.io/badge/Status-Completed-brightgreen"/>
</p>

---

## 📌 Overview

This project is a **Student Management REST API** built using **Spring Boot**.  
It supports full CRUD operations and integrates an external API to simulate real-world enterprise systems like CRM (Salesforce).

---

## ✨ Features

✔️ CRUD Operations (Create, Read, Update, Delete)  
✔️ Clean Layered Architecture  
✔️ External API Integration using `RestTemplate`  
✔️ JSON-based communication  
✔️ Tested using Postman  
✔️ Scalable backend structure  

---

## 🛠️ Tech Stack

| Technology     | Usage                     |
|---------------|--------------------------|
| Java          | Core Programming         |
| Spring Boot   | Backend Framework        |
| JPA/Hibernate | Database ORM             |
| H2 / MySQL    | Database                 |
| REST API      | Communication            |
| Postman       | Testing                  |
| Git & GitHub  | Version Control          |

---

## 🔗 API Endpoints

| Method | Endpoint                | Description              |
|--------|------------------------|--------------------------|
| POST   | `/students`            | Add student              |
| GET    | `/students`            | Get all students         |
| GET    | `/students/{id}`       | Get student by ID        |
| PUT    | `/students/{id}`       | Update student           |
| DELETE | `/students/{id}`       | Delete student           |
| GET    | `/students/external`   | External API data        |

---

## ▶️ Run the Project

```bash
mvn spring-boot:run