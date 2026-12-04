🚆 Railway Ticket Reservation System
A Java-based railway management and ticket reservation application built using Data Structures & Algorithms, MySQL, and JDBC.

Java MySQL DSA GitHub

BS Computer Science | Semester III | Section C | Fall 2026

Sukkur IBA University — Department of Computer Science

📌 Project Overview
The Railway Ticket Reservation System is a Java-based application developed as a semester project for the Data Structures and Algorithms course.

It provides two separate workspaces: Admin and User, allowing administrators to manage railway operations while users can search for trains and manage their reservations.

The project demonstrates the practical implementation of fundamental data structures in a real-world application, with MySQL handling persistent data storage through JDBC.

✨ Features
Admin Module
Admin login and registration
Add, view, search, update, and delete trains
Manage railway routes and stations
Manage train schedules
Manage seats and ticket records
Logout functionality
User Module
User login and authentication
View and update profile
Search available trains
Select schedules and seats
Book railway tickets
View booking history
Cancel reservations
Logout functionality
🧠 Data Structures & Algorithms
Five major data structures are implemented in the project:

Data Structure	Implementation Class	Application
Binary Search Tree	TrainBST	Train management and searching
Queue	TicketQueue	Ticket management
Circular Queue	SeatCircularQueue	Seat management
Min Heap	ScheduleMinHeap	Schedule management
Doubly Linked List	StationDoublyLinkedList	Station management
Implementation Details
Binary Search Tree: Organizes train records and supports insertion, searching, updating, and deletion.
Queue: Demonstrates FIFO processing for ticket-related operations.
Circular Queue: Uses circular movement to manage seat-related operations.
Min Heap: Organizes schedules using priority-based operations.
Doubly Linked List: Supports forward and backward traversal of railway stations.
🛠️ Technologies Used
Technology	Purpose
Java	Core application development
MySQL	Database management
JDBC	Database connectivity
MySQL Connector/J 9.6.0	MySQL database driver
Git & GitHub	Version control and project hosting
PowerShell	Compilation and execution
Application Interface: Command-Line Interface (CLI)

📁 Project Structure
Railway-Reservation-System/
│
├── main.java
├── railway.sql
│
├── db/
│   └── ConnectionDb.java
│
├── admin/
├── user/
├── Train/
├── Ticket/
├── Seat/
├── Schedule/
├── Route/
├── Station/
│
└── gui/
Main DSA Classes
Train/       → TrainBST
Ticket/      → TicketQueue
Seat/        → SeatCircularQueue
Schedule/    → ScheduleMinHeap
Station/     → StationDoublyLinkedList
⚙️ Installation & Setup
1. Requirements
Make sure the following software is installed:

Windows Operating System
Java JDK 11 or newer
MySQL Server
MySQL Workbench
MySQL Connector/J 9.6.0
Windows PowerShell
Verify Java installation:

java -version
javac -version
2. Clone the Repository
git clone YOUR_REPOSITORY_URL
Navigate to the project directory:

cd Railway-Reservation-System
3. Set Up the Database
Start MySQL Server.
Open MySQL Workbench.
Open the railway.sql file.
Execute the SQL script.
Verify that the database and tables have been created.
4. Configure Database Connection
Open:

db/ConnectionDb.java
Update the database URL, username, and password according to your local MySQL configuration.

5. Compile the Project
Open PowerShell in the project directory and execute:

javac -cp ".;mysql-connector-j-9.6.0.jar" main.java db/*.java admin/*.java Route/*.java Schedule/*.java Seat/*.java Station/*.java Ticket/*.java Train/*.java user/*.java gui/*.java
6. Run the Application
java -cp ".;mysql-connector-j-9.6.0.jar" Main
The application will start in the terminal.

Note: Keep mysql-connector-j-9.6.0.jar in the project root directory when using the above commands.

🔐 Application Login
When the application starts, the main menu provides two options:

===== TRAIN TICKET RESERVATION SYSTEM =====

1. Admin Login
2. User Login

Enter your choice:
Admin Dashboard
After successful admin authentication:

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
User Dashboard
After successful user authentication:

===== USER DASHBOARD =====

Welcome, Muhammad Ali

1. View My Profile
2. Update My Profile
3. Search Trains
4. Book Ticket
5. View My Bookings
6. Cancel Ticket
7. Logout
🔑 Demo Login Credentials
The following accounts are provided for demonstration purposes.

Account	Username / CNIC	Password
Admin	admin123	train2004
User	32103-7800976-9	Ali123
Note: These are demonstration credentials. Do not use real or sensitive passwords in a public repository.

🗄️ Database
The application uses MySQL to store and manage railway-related information.

The database includes:

User and administrator records
Train information
Railway routes and stations
Train schedules
Seat information
Ticket reservations
Database Script: railway.sql

Connectivity: JDBC

🎯 Project Objectives
Apply fundamental Data Structures and Algorithms to a practical application.
Develop a railway ticket reservation system using Java.
Implement and integrate different data structures.
Connect Java applications with MySQL using JDBC.
Improve programming, debugging, and problem-solving skills.
Gain practical experience in collaborative software development.
🎬 Project Demonstration
A video demonstration of the Railway Ticket Reservation System is available below:

▶ Watch Project Demonstration on YouTube

🔗 GitHub Repository
Railway Ticket Reservation System — GitHub

👥 Project Team
No.	Name	CMS ID
1	Zohaib Ahmad	023-25-0191
2	Yasir Ali	023-25-0188
3	Muhammad Zeeshan	023-25-0190
Academic Information
University: Sukkur IBA University
Department: Computer Science
Course: Data Structures and Algorithms
Semester: III
Section: C
Session: Fall 2026
Developed with Java, MySQL, and Data Structures & Algorithms.

Sukkur IBA University | Fall 2026
