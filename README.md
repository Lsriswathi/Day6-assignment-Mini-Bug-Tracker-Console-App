# 🐞 Bug Tracker Console App

A console-based Java application developed as part of the Day 6 Integrated Assessment.  
This project combines OOP concepts, Exception Handling, JDBC, PostgreSQL, and Menu-Driven Programming.

---

## 🚀 Features

- Add Bug
- Add Task
- View All Issues
- Update Bug Status
- Delete Bug
- Custom Exception Handling
- PostgreSQL Database Integration
- File Logging using `error.log`

---

## 🛠 Technologies Used

- Java
- OOP Concepts
- JDBC
- PostgreSQL
- Maven

---

## 📁 Project Structure

src/main/java/

├── com/day6/

│   ├── App.java

│   ├── dao/

│   │   └── BugDAO.java

│   ├── exceptions/

│   │   ├── EmptyTitleException.java

│   │   └── InvalidSeverityexception.java

│   ├── models/

│   │   ├── Issue.java

│   │   ├── Bug.java

│   │   ├── Task.java

│   │   └── User.java

│   ├── services/

│   │   └── IssueService.java

│   └── util/

│       └── DBUtil.java

---

## 🗄 Database Setup

### Create Database

```sql
CREATE DATABASE bugtracker;
```

### Create Table

```sql
CREATE TABLE bugs (
    id SERIAL PRIMARY KEY,
    title VARCHAR(100),
    severity VARCHAR(50),
    assigned_to VARCHAR(100),
    status VARCHAR(50)
);
```

---

## ▶️ Run Project

### Compile

```bash
mvn clean compile
```

### Run

```bash
mvn exec:java
```

---

## 📋 Menu

```text
==============================
      BUG TRACKER MENU
==============================
1. Add Bug
2. Add Task
3. View All Issues
4. Update Bug Status
5. Delete Bug
6. Exit
```

---

## ✅ Sample Output

```text
====== BUGS (DB) ======
1 | Login Issue | High | Arun | RESOLVED
2 | Payment Error | Medium | Kumar | IN_PROGRESS

====== TASKS (MEMORY) ======
Dashboard UI | Ravi | 3
```

---

## 📌 Concepts Covered

- Abstraction
- Inheritance
- Polymorphism
- Encapsulation
- Exception Handling
- JDBC CRUD Operations
- DAO Pattern
- File Handling

---

## 👨‍💻 Author

SRISWATHI L