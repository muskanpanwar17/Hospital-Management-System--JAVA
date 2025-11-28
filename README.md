
# Hospital Management System (Java CLI)

A small Java-based Hospital Management System (HMS) CLI demonstrating a simple JDBC-backed application to manage doctors, patients, and appointments.

---

## 🔍 Overview

- Project language: Java (no build tool configured)
- CLI application using JDBC and MySQL
- Simple features: add/view patients, view doctors, and book appointments

---

## 📁 Project Structure

- `src/` - Java source files
  
  - `hospitalManagementSystem/` - package containing main application logic
    - `JMS.java` - main HMS program (contains `main()`; runs the CLI)
    - `Doctor.java` - Doctor model/DB access
    - `Patient.java` - Patient model/DB access
- `lib/` - third-party libraries (MySQL connector jar)
- `bin/` - compiled classes (will be generated after compilation)

---

## ✅ Prerequisites

- Java 17 or later (Java 21 recommended, this repo is tested using Java 21)
- MySQL Server (set up a database called `hospital` or update the connection settings in `JMS.java`)
- MySQL Connector/J jar located in the `lib/` folder (the repo currently contains `mysql-connector-j-9.5.0.jar`)

---

## 🛠 Database Setup

Run the following SQL commands to create the `hospital` database and required tables:

```sql
CREATE DATABASE IF NOT EXISTS hospital;
USE hospital;

CREATE TABLE IF NOT EXISTS doctor (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  specialization VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS patients (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  age INT,
  gender VARCHAR(10)
);

CREATE TABLE IF NOT EXISTS appointments (
  id INT AUTO_INCREMENT PRIMARY KEY,
  patient_id INT NOT NULL,
  doctor_id INT NOT NULL,
  appointment_date DATE,
  FOREIGN KEY (patient_id) REFERENCES patients(id),
  FOREIGN KEY (doctor_id) REFERENCES doctor(id)
);

-- Optional: sample doctors
INSERT INTO doctor (name, specialization) VALUES ('Dr. Mohit', 'Cardiology');
INSERT INTO doctor (name, specialization) VALUES ('Dr. Priya', 'Pediatrics');
```

Make sure the MySQL server is running, and update the connection settings in `src/hospitalManagementSystem/JMS.java` if your username, password, or host differ.

---

## ⚙️ Configure DB credentials

Open `src/hospitalManagementSystem/JMS.java` and update the `URL`, `USERNAME`, and `PASSWORD` fields to match your MySQL environment, for example:

```java
private static final String URL = "jdbc:mysql://localhost:3306/hospital";
private static final String USERNAME = "root";
private static final String PASSWORD = "yourpassword";
```
You can also set these via environment variables (optional). The program checks these env vars and falls back to the defaults embedded in the class.

On Windows `cmd.exe`, set them like this (then run the `java` command in the same shell):

```cmd
set DB_URL=jdbc:mysql://localhost:3306/hospital
set DB_USER=root
set DB_PASSWORD=yourpassword
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" hospitalManagementSystem.JMS
```

---

## 📦 Build & Run (Windows - cmd.exe)

1) From the project root (the folder containing `src/`, `lib/`, and `bin/`), compile the project:

```cmd
md bin
javac -d bin -cp "lib\mysql-connector-j-9.5.0.jar" src\App.java src\hospitalManagementSystem\*.java
```

2) Run the program (the main CLI entry is `hospitalManagementSystem.JMS`):

```cmd
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" hospitalManagementSystem.JMS
```

Note: If you want to run the default `App` class instead, use:

```cmd
java -cp "bin;lib\mysql-connector-j-9.5.0.jar" App
```

---

## 🧭 How to Use

When you run `hospitalManagementSystem.JMS`, you'll see a menu:

1. Add Patient
2. View Patients
3. View Doctors
4. Book Appointment
5. Exit

Use the number choices to navigate and perform actions.

---











