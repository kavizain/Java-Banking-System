# Java Banking System (OOP Project)

Project Overview:
Banking Management System
This project is a console-based backend simulation designed to mirror real-world banking operations. It serves as a practical application of Object-Oriented Programming (OOP) in Java, moving beyond simple syntax to solve complex logical problems.

By focusing on the backend, this system ensures that data remains secure, accounts are managed accurately, and transactions are logged with full transparency.

Technical Foundations
To build a scalable architecture, I utilized the core pillars of Java:

Encapsulation: All sensitive data, such as account balances and customer IDs, are kept private. Access is strictly controlled through validated getter and setter methods to prevent unauthorized data modification.

Inheritance & Abstraction: I designed a hierarchical structure where a general Account class acts as a blueprint. This allows SavingsAccount and CurrentAccount to inherit shared traits while maintaining their own unique business rules.

Polymorphism: This allows the system to treat different account types uniformly while executing specific logic—like calculating interest for savings or managing overdrafts for current accounts—at runtime.

Data Management: The system uses ArrayList for dynamic storage, allowing for a flexible number of customers and a growing history of transactions without the constraints of fixed-size arrays.

System Architecture
The project is organized into a modular package structure to ensure that each class has a single, clear responsibility.

File Structure and Roles
Main.java: The control center. It handles the user interface and coordinates user inputs with the system logic.

Bank.java: The brain of the operation. It manages the collection of customers and orchestrates high-level tasks like account lookups.

Customer.java: Represents the user. It stores personal profiles and links them to their respective financial accounts.

Account.java: The foundation. An abstract class that defines the essential properties of any bank account.

SavingsAccount.java & CurrentAccount.java: Specialized implementations. These handle the specific nuances of different banking products.

Transaction.java: The auditor. It creates a permanent record of every deposit, withdrawal, and transfer for a complete history.

Key Functionalities
Onboarding: Securely register new customers and assign unique identifiers.

Account Flexibility: Users can choose to open and manage multiple account types based on their needs.

Financial Movement: Robust logic for deposits and withdrawals, including real-time balance updates.

Internal Transfers: Enables the secure movement of funds between different accounts within the system.

Activity Tracking: A comprehensive transaction history that allows users to review their financial journey.

Deployment and Execution
The project is designed to run in any standard Java environment.

Clone the Source: git clone https://github.com/kavi_zain/BankingSystem.git

Environment Setup: Open the repository in your preferred IDE (VS Code, IntelliJ, or Eclipse).

Run: Navigate to src/bank/Main.java and execute the file. The system will guide you through the operations via the terminal.

The Path Forward
This project acts as a strategic stepping stone. While the current version focuses on core logic, the roadmap for this application includes:

Persistence: Transitioning from volatile memory to permanent storage using SQL databases.

Security: Adding an authentication layer with encrypted passwords.

Modernization: Refactoring the backend into a RESTful API using the Spring Boot framework.

Author: Kaviya K ECE Student | Java Developer | Aspiring Software Engineer
