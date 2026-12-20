# Campus Lost & Found System

A simple Java-based desktop application developed using **Java Swing and Object-Oriented Programming (OOP)**. This application helps university students manage lost and found items on campus.

## Project Overview

Campus Lost & Found System allows users to record lost or found items, search for items by ID, update item information, and delete records.

## Features

- Add new lost or found items
- View all item records
- Search items by Item ID
- Update item information
- Delete item records
- Mark items as Returned
- Prevent duplicate Item IDs
- User-friendly graphical interface

## Technologies Used

- Java
- Java Swing
- ArrayList
- Object-Oriented Programming
- Exception Handling

## OOP Concepts Implemented

| Concept | Implementation |
|---|---|
| Abstraction | Abstract Item class |
| Inheritance | LostItem and FoundItem extend Item |
| Encapsulation | Private attributes with getters and setters |
| Polymorphism | Overridden getType() method |
| ArrayList | Store item records |

## Project Structure

```text
CampusLostFound/
│
└── src/
|   ├── main/
|   │   └── Main.java
|   ├── model/
|   │   ├── Item.java
|   │   ├── LostItem.java
|   │   └── FoundItem.java
|   ├── service/
|   │   └── ItemService.java
|    └── ui/
|        └── LostFoundGUI.java
└── run.bat

```

## Sample Item Records

| Item ID | Item Name | Category | Location | Type | Status |
|---|---|---|---|---|---|
| LF101 | Wallet | Personal | Library | Lost | Lost |
| LF102 | Smartphone | Electronics | Cafeteria | Found | Found |
| LF103 | Calculator | Academic | Room 302 | Lost | Lost |

## How to Run

1. Clone or download this repository.
2. Open the project in Eclipse, IntelliJ IDEA, or VS Code.
3. Make sure Java JDK is installed.
4. Open `src/main/Main.java`.
5. Run the Main class.

## Storage

This project uses Java ArrayList for temporary data storage. Records are cleared when the application is closed.

## Author

**Shahidul Alif**

Department of Software Engineering  
Daffodil International University

## Project Type

Object Oriented Programming (OOP) Academic Project.
