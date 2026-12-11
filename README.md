# 🎬 Movie Booking System

## 📌 Project Overview
The **Movie Booking System** is a Java-based console application developed using **JDBC** and **Oracle Database**. It allows customers to check available movies, view seat availability, book movie tickets, manage payment status, and cancel bookings.

The project focuses on implementing robust JDBC database connectivity and manual transaction management using **Commit**, **Rollback**, and **Savepoints**.

---

## 🛠️ Technologies Used
- **Programming Language:** Core Java
- **Database:** Oracle Database (Oracle SQL)
- **Database Connectivity:** JDBC (`PreparedStatement`, `ResultSet`)
- **IDE:** Eclipse

---

## ✨ Features

### 1. Movie Show Availability
- Display all available movies.
- Search specific movies using `Movie ID`.
- Check real-time available seat counts.

### 2. Ticket Booking
- Enter `Customer ID` and select a seat number.
- Generate and record `Booking ID` in the database.
- Automatically decrement available seat count upon booking.

### 3. Payment Management
- Confirm payment or keep payment status pending.
- Track customer payment records and update booking status accordingly.

### 4. Ticket Cancellation
- Retrieve booking details using `Customer ID`.
- Cancel booked tickets, update payment status, and restore available seat counts.
- Safely trigger transaction rollback if any step in the cancellation process fails.

### 5. JDBC Transaction Management
- Manual transaction control (`setAutoCommit(false)`).
- Atomic **Commit** and **Rollback** handling.
- Granular recovery using **Savepoints**.

---

## 📂 Project Structure
```text
MovieBookingSystem/
├── src/
│   └── movieBookingSystem/
│       ├── Main.java           # Entry point and console menu
│       ├── Opration.java       # Core booking, payment, and transaction logic
│       └── ConnectionDB.java   # Oracle JDBC connection configuration
├── .gitignore
└── README.md
```

---

## 🗄️ Database Schema
The application uses three core Oracle Database tables:

| Table Name | Purpose |
| :--- | :--- |
| `MovieSeatAvailability` | Stores movie details and real-time available seat counts |
| `MovieBookingDetails` | Stores customer booking records and seat assignments |
| `MovieBookingCustomerPayment` | Tracks customer payment status and confirmation |

---

## ⚙️ Database Configuration & Setup
1. Install and start **Oracle Database**.
2. Create the required tables (`MovieSeatAvailability`, `MovieBookingDetails`, `MovieBookingCustomerPayment`).
3. Update your database URL, username, and password in `ConnectionDB.java`.
4. Add the **Oracle JDBC Driver (`ojdbc`)** to your project's Build Path.
5. Ensure JDBC auto-commit is disabled (`conn.setAutoCommit(false)`) for manual transaction control.

---

## 🚀 How to Run the Project
1. **Clone this repository:**
   ```bash
   git clone https://github.com
   ```
2. **Open Eclipse IDE** and import the folder as an *Existing Java Project*.
3. **Add the Oracle JDBC Driver** (`ojdbc8.jar` or `ojdbc11.jar`) to the Build Path.
4. **Configure credentials** in `src/movieBookingSystem/ConnectionDB.java`.
5. **Run `Main.java`** to launch the console application.

---

## 🧠 Concepts Practiced
- Core Java & Object-Oriented Programming (OOP)
- JDBC Connectivity (`Connection`, `PreparedStatement`, `ResultSet`)
- SQL DDL/DML Queries & Relational Table Design
- ACID Transaction Management (`Commit`, `Rollback`, `Savepoint`)
- Structured Exception Handling

---

⭐ *If you find this project useful, feel free to star the repository!*
