Bank Management System
This is a simple, desktop-based bank management system developed using Java Swing (JFrames) for the front-end and MySQL for the back-end database. The application is designed to simulate basic banking operations, providing a foundational understanding of how to manage user accounts and transactions.

(NOTE: I don't own this code, i followed a tutorial of a youtuber and coded this)

Features:

User Authentication: Secure sign-up and sign-in functionality for new and existing users.

ATM Operations:

Deposit: Add funds to an account.

Withdrawal: Remove funds from an account.

Balance Inquiry: Check the current account balance.

Mini Statement: View a brief history of recent transactions.

Fast cash: fast cash like 1000 rs,2000rs,5000 rs.

Change pin: change to new pin.

Technologies Used:

Front-end: Java Swing (JFrames)

Back-end: MySQL

IDE: Eclipse.

How to Run the Project
Clone the Repository:

Bash

git clone: (https://github.com/shivaram-code/Bank.git)
Set up the Database:

Create a MySQL database named bank_management_system.

Import the provided SQL file (mysql-connector-java-8.0.28.jar) to set up the necessary tables (e.g., users, transactions). If not, you'll need to create the tables manually.

Configure the Connection:

Open the project in your IDE.

Locate the database connection file Conn.java and update the database credentials (username, password) to match your local MySQL setup.

Run the Application:

Run the main class Login.java to start the application.

Project by
-Shivaram.
