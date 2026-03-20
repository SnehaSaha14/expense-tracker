# 💸 Expense Tracker API

A robust **Spring Boot** based REST API to manage daily expenses including adding, updating, deleting, and retrieving expenses. Built using clean architecture and industry-standard backend practices. 🚀

![Java](https://img.shields.io/badge/Java-17-orange)
![SpringBoot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
![Postman](https://img.shields.io/badge/Tools-Postman-ff69b4)

---

## 🧠 Overview

The **Expense Tracker API** helps users manage their daily financial records efficiently.

### ✅ Key Features
- Add new expenses
- Retrieve all expenses
- Get expense by ID
- Update existing expense
- Delete expense
- Category-based tracking (Food, Rent, Travel, etc.)

---

## 🛠 Tech Stack

| Layer                | Technology                  |
|---------------------|---------------------------|
| Backend Framework   | Spring Boot (v3.x)        |
| Language            | Java 17                   |
| Database            | MySQL                     |
| ORM                 | Spring Data JPA (Hibernate) |
| Architecture        | Layered MVC               |
| Build Tool          | Maven                     |

---

## 📁 Project Structure

```text
expense-tracker/
├── src/
│   ├── main/
│   │   ├── java/com/expensetracker/app/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   └── model/
│   └── resources/
│       └── application.properties
├── postman/
│   └── expense-tracker-postman-collection.json
└── pom.xml
````

---

## 🌐 API Endpoints

### 📌 Expense Management

| Method | Endpoint           | Description       |
| ------ | ------------------ | ----------------- |
| POST   | /api/expenses      | Add new expense   |
| GET    | /api/expenses      | Get all expenses  |
| GET    | /api/expenses/{id} | Get expense by ID |
| PUT    | /api/expenses/{id} | Update expense    |
| DELETE | /api/expenses/{id} | Delete expense    |

---

## 📦 Sample Request

### ➕ Add Expense

```json
{
  "title": "House Rent",
  "amount": 8000,
  "category": "Rent",
  "date": "2026-03-01"
}
```

---

### ✏️ Update Expense

```json
{
  "title": "Food",
  "amount": 1000.5,
  "category": "Dining",
  "date": "2026-03-18"
}
```

---

## 🚀 Getting Started

### 1️⃣ Clone Repository

```bash
git clone https://github.com/your-username/expense-tracker.git
cd expense-tracker
```

---

### 2️⃣ Configure Database

Update in:

`src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_db
spring.datasource.username=root
spring.datasource.password=nano
spring.jpa.hibernate.ddl-auto=update
```

---

### 3️⃣ Run Application

```bash
mvn spring-boot:run
```

OR run `ExpenseTrackerApplication.java` from your IDE.

---

## 🧪 Testing with Postman

* Import collection from `/postman` folder
* Ensure server is running at:

```
http://localhost:8080
```

### Example APIs:

```
GET /api/expenses
POST /api/expenses
PUT /api/expenses/1
DELETE /api/expenses/10
```

---

## 🎯 Why This Project Stands Out

* Clean **REST API design**
* Proper **layered architecture**
* Real-world **CRUD operations**
* Easy to extend and scale
* Beginner to intermediate backend project

---

## 🔒 Future Improvements

- Global Exception Handling using @ControllerAdvice
- Input validation using Jakarta Validation
- DTO pattern implementation
- Unit and integration testing


---

## 👩‍💻 Author

**Sneha Saha**
BCA Student | Java & Spring Boot Enthusiast 🚀

---

## 🌐 Connect With Me

[![GitHub](https://img.shields.io/badge/GitHub-Follow-black?style=for-the-badge\&logo=github)](https://github.com/SnehaSaha14)

