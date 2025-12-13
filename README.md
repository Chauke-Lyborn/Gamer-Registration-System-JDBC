# Gamer Registration System (Java + GUI + Database + JUnit Project)

## Overview
This project simulates a registration system for the South African National
Computer Gamers Association (SANCGA).  
It allows both amateur and professional gamers to register, stores their data
in a database, calculates discounts, generates registration codes, and provides
a Swing-based GUI to manage gamer information.

The system demonstrates:
  - Object-Oriented Programming (abstract classes, inheritance, polymorphism)
  - Code generation logic
  - Discount calculation based on gamer type
  - Swing GUI development
  - Database connectivity (JDBC)
  - Unit testing with JUnit

---

## Features

### Gamer Registration
- Supports **Amateur** and **Professional** gamers
- Amateur gamers have categories:  
  - Learner (1)  
  - Student (2)  
  - Adult (3)
- Professional gamers provide rank and registered years
- Automatically generates a **unique registration code**:
  - Amateur: `A + ID + "-" + categoryDigit`
  - Professional: `P + rank(2 digits) + age(2 digits) + "-" + registeredYears(2 digits)`

### Discount Calculation
- Professional fee: R500, 5% discount per registered year (max 50%)  
- Amateur fee: R250  
  - Students: 20%  
  - Learners ≥16 years: 30%  
  - Learners <16 years: 40%  

### Database Management (GamerDA)
- `initialiseConnection()` → connect to `gamersdb` database  
- `addNewGamer()` → add amateur or professional gamer to `tblGamers`  
- `returnAllGamers()` → fetch all gamers  
- `calcAverageAge()` → calculate average age of amateur gamers  
- `updateCategory(code, category)` → update gamer category and registration code  

### GUI Application
- Single JFrame form
- Combo boxes populated dynamically:
  - `cmboRank` → 0 to 99  
  - `cmboAge` → 10 to 80
- Buttons:
  - **Register Gamer** → adds a new gamer  
  - **View All** → displays all gamers  
  - **Average Age** → shows average age of amateur gamers  
  - **Update Category** → updates gamer category using input dialog  

---

## Technologies Used
- **Programming Language:** Java  
- **Framework:** Swing GUI / JUnit Testing  
- **Database:** MySQL (`gamersdb`)  
- **IDE:** NetBeans
- **JDBC Driver:** MySQL Connector/J

---

## Database Setup

1. **Create a Database:**
   ```sql
   CREATE DATABASE Gamers;
   ```
2. **Use the Database:**
   ```sql
   USE Gamers;
   ```
3. **Create Tables:**

   - **Gamers Table:**
     ```sql
     CREATE TABLE tblGamers (
        Gamer_Code VARCHAR(12)   Primary Key,
        Gamer_ID VARCHAR(8)  NOT NULL,
        Full_Name VARCHAR(25) NOT NULL,
        Age   INT(2) NOT NULL,
        Years_Registered INT(2) NULL,
        Rank INT NULL,
        Registration_Fee_Paid DOUBLE NOT NULL
     ); 

---

## Usage Instructions
1. Create the database `gamersdb` and table `tblGamers`.  
2. Run the JFrame GUI form in NetBeans.  
3. Enter gamer details (ID, Name, Age, Category/Rank/Registered Years).  
4. Select **Amateur** or **Professional**.  
5. Click **Register Gamer** to store the gamer in the database.  
6. Click **View All** to see all registered gamers.  
7. Use **Average Age** to calculate and display the average age of amateurs.  
8. Use **Update Category** to change a gamer’s category; registration code updates automatically.  
9. Registration codes and discounts are calculated automatically.

---

## Author
This project was developed to practice Java OOP, GUI development, database
integration, exception handling, and JUnit testing.
