🎬 Movie Booking System

 Project Overview

The Movie Booking System is a Java-based console application developed using JDBC and Oracle Database. It allows customers to check available movies, view seat availability, book movie tickets, manage payment status, and cancel bookings.

The project focuses on implementing JDBC database connectivity and transaction management using Commit, Rollback, and Savepoints.

 Technologies Used

Programming Language: Java

Database: Oracle Database

Database Connectivity: JDBC

IDE: Eclipse

SQL: Oracle SQL

 Features

1. Movie Show Availability

Display available movies.

Search movies using Movie ID.

Check available seats.

2. Ticket Booking

Enter Customer ID.

Select seat number.

Generate and enter Booking ID.

Store booking details in the database.

Update available seat count.

3. Payment Management

Confirm or keep payment pending.

Maintain customer payment status.

Update booking status based on payment confirmation.

4. Ticket Cancellation

Search booking details using Customer ID.

Cancel movie ticket.

Update payment status.

Restore available seat count.

Use transaction rollback if cancellation fails.

5. JDBC Transaction Management

Commit transactions.

Rollback transactions.

Create and manage Savepoints.

Project Structure

MovieBookingSystem/
│
├── src/
│   └── movieBookingSystem/
│       ├── Main.java
│       ├── Opration.java
│       └── ConnectionDB.java
│
├── .classpath
├── .project
├── .gitignore
└── README.md

Database Tables

The application uses the following Oracle database tables:

Table Name

Purpose

MovieSeatAvailability

Stores movie and seat availability

MovieBookingDetails

Stores customer booking details

MovieBookingCustomerPayment

Stores customer payment status

Database Configuration

Install and configure Oracle Database.

Create the required database tables.

Configure database connectivity in ConnectionDB.java.

Add the Oracle JDBC Driver to the Eclipse Build Path.

Ensure JDBC auto-commit is disabled for transaction management.
How to Run the Project

Clone this repository:

git clone https://github.com/YOUR-USERNAME/MovieBookingSystem.git

Open Eclipse IDE.

Import the project as an existing Java project.

Configure Oracle Database connectivity.

Add the Oracle JDBC Driver.

Run Main.java.

Concepts Practiced

Core Java

Object-Oriented Programming

JDBC Connectivity

PreparedStatement

ResultSet

SQL Queries

Database Transactions

Commit and Rollback

Savepoint Management

Exception Handling

⭐ If you find this project useful, feel free to explore the repository!