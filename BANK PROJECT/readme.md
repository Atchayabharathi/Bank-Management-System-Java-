# 🏦 Bank Management System (Java)

## 📘 Project Overview
This project is a simple **Bank Management System** built in **Java** that demonstrates key **Object-Oriented Programming (OOP)** principles such as **Encapsulation**, **Data Hiding**, and **Constructors**.  
It models a real-world banking system where **one bank** manages **multiple customer accounts**.

---

## 💡 Features
- Create **Bank** and **Account** objects using **private constructors** and **static factory methods**.
- Demonstrates **Encapsulation** by using private fields with public getter methods.
- Display complete **bank** and **account details**.
- Count and display the **total number of Saving Accounts**.
- Organized structure using three main classes — `Account`, `Bank`, and `UIforBank`.

---

## 🧱 Class Structure

### 🧩 Account.java
- Represents an individual customer account.  
- Stores account holder name, account type, account number, and balance.  
- Uses a private constructor and a static `getAccRef()` method for object creation.  
- Includes `detailsOfAccount()` to display account information.

### 🏛️ Bank.java
- Represents a bank with its name, branch, and IFSC code.  
- Holds an array of multiple `Account` objects.  
- Uses a static `getBank()` method for object creation.  
- Includes methods to display bank details and count total saving accounts.

### 💻 UIforBank.java
- Main class that connects the `Bank` and `Account` classes.  
- Creates multiple accounts and assigns them to a single bank.  
- Displays bank details, account details, and summary information.

---

## ⚙️ Technologies Used
- **Language:** Java  
- **Concepts:** Object-Oriented Programming (Encapsulation, Classes, Constructors, Arrays)  
- **IDE Recommended:** IntelliJ IDEA / Eclipse / VS Code