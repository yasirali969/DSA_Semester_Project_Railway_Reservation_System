# 🚆 Railway Ticket Reservation System

<p align="center">
  <strong>A Java-Based Railway Management & Ticket Reservation System</strong>
  <br>
  Built using Java, MySQL, JDBC, and Data Structures & Algorithms
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-11%2B-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/Database-MySQL-blue?logo=mysql" />
  <img src="https://img.shields.io/badge/Connectivity-JDBC-red" />
  <img src="https://img.shields.io/badge/DSA-Implemented-success" />
  <img src="https://img.shields.io/badge/Platform-Windows-lightgrey?logo=windows" />
</p>

---

## 🎓 Academic Information

| Detail | Information |
|---|---|
| **University** | Sukkur IBA University |
| **Department** | Department of Computer Science |
| **Degree** | BS Computer Science |
| **Course** | Data Structures and Algorithms |
| **Semester** | III |
| **Section** | C |
| **Session** | Fall 2026 |

---

## 📌 Project Overview

The **Railway Ticket Reservation System** is a Java-based semester project developed as part of the Data Structures and Algorithms course at Sukkur IBA University.

The application provides two separate workspaces: **Admin** and **User**, enabling administrators to manage railway operations while users can search for trains, reserve seats, book tickets, and manage their reservations.

The primary objective of this project is to demonstrate the practical implementation of fundamental Data Structures and Algorithms in a real-world application.

Java handles the application logic, MySQL manages persistent data storage, and JDBC establishes communication between the application and the database.

## ✨ Key Features

### 🔐 Admin Module

- Admin Login and Registration
- Add, View, Search, Update, and Delete Trains
- Manage Railway Routes
- Manage Railway Stations
- Manage Train Schedules
- Manage Seats
- Manage Ticket Records
- Logout Functionality

### 👤 User Module

- User Login and Authentication
- View User Profile
- Update Personal Information
- Search Available Trains
- View Train Schedules
- Select Available Seats
- Book Railway Tickets
- View Booking History
- Cancel Reservations
- Logout Functionality

---

## 🧠 Data Structures & Algorithms

One of the major objectives of this project is to integrate fundamental data structures into practical railway management operations.

Five major data structures have been implemented:

| Data Structure | Implementation Class | Application |
|---|---|---|
| Binary Search Tree (BST) | `TrainBST` | Train management and searching |
| Queue | `TicketQueue` | Ticket-related operations |
| Circular Queue | `SeatCircularQueue` | Seat management |
| Min Heap | `ScheduleMinHeap` | Schedule management |
| Doubly Linked List | `StationDoublyLinkedList` | Station management |

### Implementation Details

**1. Binary Search Tree (BST)**
- Organizes train records.
- Supports insertion and searching.
- Implements updating and deletion operations.

**2. Queue**
- Follows the FIFO (First In, First Out) principle.
- Demonstrates sequential processing of ticket-related operations.

**3. Circular Queue**
- Uses circular movement to manage seat-related operations.
- Efficiently reuses available positions in the queue.

**4. Min Heap**
- Organizes train schedules using priority-based operations.
- Supports efficient access to the minimum-priority element.

**5. Doubly Linked List**
- Maintains railway station records.
- Supports forward and backward traversal.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| MySQL | Relational database management |
| JDBC | Java–MySQL connectivity |
| MySQL Connector/J 9.6.0 | MySQL database driver |
| Git | Version control |
| GitHub | Source code hosting and collaboration |
| PowerShell | Compilation and execution |

**Application Interface:** Command-Line Interface (CLI)

---

## 📁 Project Structure

```text
Railway-Reservation-System/
│
├── main.java
├── railway.sql
├── mysql-connector-j-9.6.0.jar
│
├── db/
│   └── ConnectionDb.java
│
├── admin/
│
├── user/
│
├── Train/
│   └── TrainBST.java
│
├── Ticket/
│   └── TicketQueue.java
│
├── Seat/
│   └── SeatCircularQueue.java
│
├── Schedule/
│   └── ScheduleMinHeap.java
│
├── Route/
│
├── Station/
│   └── StationDoublyLinkedList.java
│
└── gui/
```

---

## ⚙️ Installation & Setup

Follow these steps to run the project on your local machine.

### 1. Prerequisites

Make sure the following software is installed:

- Windows Operating System
- Java JDK 11 or newer
- MySQL Server
- MySQL Workbench
- MySQL Connector/J 9.6.0
- Windows PowerShell
- Git

Verify your Java installation:

```powershell
java -version
javac -version
```

### 2. Clone the Repository

Open PowerShell and execute:

```powershell
git clone YOUR_REPOSITORY_URL
```

Navigate to the project directory:

```powershell
cd Railway-Reservation-System
```

### 3. Configure the Database

1. Start your MySQL Server.
2. Open MySQL Workbench.
3. Open the `railway.sql` file.
4. Execute the SQL script.
5. Verify that the database and required tables have been created successfully.

### 4. Configure Database Connectivity

Open:

```text
db/ConnectionDb.java
```

Update the database connection settings according to your local MySQL configuration:

- Database URL
- MySQL Username
- MySQL Password

### 5. Compile the Project

Open PowerShell in the root project directory and execute:

```powershell
javac -cp ".;mysql-connector-j-9.6.0.jar" main.java db/*.java admin/*.java Route/*.java Schedule/*.java Seat/*.java Station/*.java Ticket/*.java Train/*.java user/*.java gui/*.java
```

### 6. Run the Application

Execute:

```powershell
java -cp ".;mysql-connector-j-9.6.0.jar" Main
```

The application will start in the terminal.

**Important:** Keep `mysql-connector-j-9.6.0.jar` in the root project directory when using the commands above.

---

## 🖥️ Application Interface

The application starts with a main menu offering two authentication options.

### Main Menu

```text
===== TRAIN TICKET RESERVATION SYSTEM =====

1. Admin Login
2. User Login

Enter your choice:
```

### Admin Dashboard

After successful administrator authentication:

```text
===== ADMIN DASHBOARD =====

Welcome, Zeeshan

1. Manage Trains
2. Manage Routes
3. Manage Stations
4. Manage Schedules
5. Manage Seats
6. Manage Tickets
7. Register New Admin
8. Logout
```

### User Dashboard

After successful user authentication:

```text
===== USER DASHBOARD =====

Welcome, Muhammad Ali

1. View My Profile
2. Update My Profile
3. Search Trains
4. Book Ticket
5. View My Bookings
6. Cancel Ticket
7. Logout
```

---

## 🔑 Demo Login Credentials

The following accounts are provided for demonstration purposes.

| Account | Username / CNIC | Password |
|---|---|---|
| Admin | `admin123` | `train2004` |
| User | `32103-7800976-9` | `Ali123` |

> **Security Note:** These are demonstration credentials only. Never use real passwords or sensitive personal information in a public repository. Consider replacing these credentials with test accounts before publishing.

---

## 🗄️ Database Design

The application uses **MySQL** as its relational database management system.

The database stores and manages:

- User and administrator records
- Train information
- Railway routes
- Railway stations
- Train schedules
- Seat information
- Ticket reservations

| Component | Description |
|---|---|
| Database Script | `railway.sql` |
| Database System | MySQL |
| Connectivity | JDBC |
| Java Driver | MySQL Connector/J 9.6.0 |

---

## 🎯 Project Objectives

- Apply fundamental Data Structures and Algorithms to a practical application.
- Develop a railway ticket reservation system using Java.
- Implement and integrate different data structures.
- Establish Java–MySQL connectivity using JDBC.
- Improve programming, debugging, and problem-solving skills.
- Gain practical experience in collaborative software development.

---

## 🎬 Project Demonstration

A video demonstration of the Railway Ticket Reservation System is available below.

▶️ **[Watch Project Demonstration on YouTube](YOUR_YOUTUBE_VIDEO_URL)**

---

## 🔗 GitHub Repository

**[Railway Ticket Reservation System – View Source Code](YOUR_REPOSITORY_URL)**

---

## 👥 Project Team

| No. | Team Member | CMS ID |
|---|---|---|
| 1 | Zohaib Ahmad | 023-25-0191 |
| 2 | Yasir Ali | 023-25-0188 |
| 3 | Muhammad Zeeshan | 023-25-0190 |

---

## 🏛️ Academic Credits

**Sukkur IBA University**  
Department of Computer Science

BS Computer Science | Semester III | Section C  
Data Structures and Algorithms | Fall 2026

---

<p align="center">
  <strong>Developed with ❤️ using Java, MySQL, JDBC, and Data Structures & Algorithms.</strong>
  <br><br>
  <sub>Academic Semester Project | Sukkur IBA University | Fall 2026</sub>
</p>
