# Library-Managemet-System
**Project Description**

**Project Title:** Library Management System
Technology Stack: Java | Spring Boot | MySQL | React.js | REST API

**🔷 Project Overview**
Library-Management-System is a full-stack web application developed to digitize and automate the day-to-day operations of a library. The system allows administrators to manage books, register users, and track book issue and return transactions through a clean and interactive web interface.

**🔷 Objectives**
The main objectives of this project are to eliminate manual paper-based library records, provide a centralized system to manage books and members, enable real-time tracking of book availability, and maintain a complete history of all book transactions.

**🔷 Modules**
The system is divided into 3 core modules:
1. Book Management
Allows the admin to add new books to the library, view the complete list of available books, update book details like title, author, genre, and quantity, delete books that are no longer available, and search books by title or author name.
2. User Management
Allows the admin to register new library members, view all registered users, update user profile details, assign roles as ADMIN or MEMBER, and delete users from the system.
3. Transaction Management
Handles the core library operation of issuing books to members, automatically decreasing available book count when issued, recording the issue date for every transaction, processing book returns and updating available count, recording return date and changing status from ISSUED to RETURNED, and maintaining complete transaction history for all members.

**🔷 Technical Description**

**Backend** — Spring Boot (Java)
The backend is developed using the Spring Boot framework, following the MVC (Model View Controller) architecture. REST APIs are created using @RestController to handle all HTTP requests. Spring Data JPA with Hibernate ORM is used to interact with the MySQL database, which automatically generates SQL queries from Java entity classes. Each module follows a 4-layer structure of Model, Repository, Service, and Controller for clean separation of concerns.

**Database** — MySQL
Three relational tables are designed: books, users, and transactions. The transactions table maintains foreign key relationships with both the books and users tables. ENUM data types are used for role (ADMIN, MEMBER) and status (ISSUED, RETURNED) fields to ensure data integrity.

**Frontend** — React.js
The frontend is developed using React.js as a single-page application (SPA). Axios is used as the HTTP client to consume the Spring Boot REST APIs. React Router DOM handles client-side navigation between the Books, Users, and Transactions pages. Components are organized into pages, components, and services folders for clean maintainability.



