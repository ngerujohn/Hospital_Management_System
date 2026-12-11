# 🏥 Jontez Hospital Management System

## 1. Project Description

The **Jontez Hospital Management System** is a beginner-friendly Java console-based application developed to simplify basic hospital operations.

The system helps hospital staff register patients, manage doctor records, search for patients, and schedule appointments.

It provides a simple menu-driven interface that allows users to perform different hospital management operations efficiently.

## 2. Features

The system includes the following features:

- Register new patients.
- View all registered patients.
- Search for patients using their ID.
- Register new doctors.
- View all registered doctors.
- Book patient appointments.
- View all scheduled appointments.
- Validate basic user input.
- Exit the application.

## 3. Technologies Used

- **Programming Language:** Java
- **Input Handling:** Java Scanner
- **IDE:** Visual Studio Code (VS Code)
- **Application Type:** Console-based application
- **Data Storage:** Arrays (temporary memory storage)

## 4. Project Structure

```text
HospitalManagementSystem/
│
├── HospitalManagementSystem.java
└── README.md
```

## 5. Requirements

To run this project, you need:

- Java Development Kit (JDK 17 or later recommended).
- Visual Studio Code or another Java IDE.
- A terminal or command prompt.

## 6. How to Run the Project

### Step 1: Open the project

Open the HospitalManagementSystem folder in VS Code.

### Step 2: Open the terminal

Open the VS Code integrated terminal.

### Step 3: Compile the program

```bash
javac HospitalManagementSystem.java
```

### Step 4: Run the application

```bash
java HospitalManagementSystem
```

**Note:** If you use a named Java package, compile and run the program from the parent directory using the appropriate package path.

## 7. System Menu

The application provides the following menu options:

1. Register Patient
2. View All Patients
3. Search Patient
4. Register Doctor
5. View All Doctors
6. Book Appointment
7. View All Appointments
8. Exit

## 8. How the System Works

The system allows hospital staff to register patients by entering their names, ages, gender, and phone numbers.

Doctors can also be registered together with their specializations.

After registering patients and doctors, users can book appointments by selecting the patient ID, doctor ID, and appointment date.

The system stores the information temporarily using Java arrays and displays the registered records when requested.

## 9. Limitations

- The system supports a maximum of 100 patients, doctors, and appointments each.
- Data is stored temporarily in memory.
- Records are lost when the application is closed.
- There is no database integration.
- The system does not support automatic billing or payment processing.
- Appointment dates are entered manually without advanced date validation.

## 10. Future Improvements

The system can be improved by adding:

- MySQL database integration.
- Administrator login and authentication.
- Patient record editing and deletion.
- Doctor availability management.
- Appointment cancellation.
- Hospital billing and payment management.
- Automatic appointment date validation.
- Graphical User Interface (GUI) using Java Swing.

## 11. Learning Outcomes

This project demonstrates practical application of the following Java concepts:

- Classes and objects.
- Constructors.
- Arrays.
- Methods.
- Loops.
- Conditional statements.
- Switch statements.
- Scanner class.
- Basic input validation.
- Object-Oriented Programming (OOP).

## 12. Author

**Project Name:** Jontez Hospital Management System

**Programming Language:** Java

**Project Level:** Beginner

**Application Type:** Console-based

**Development Environment:** Visual Studio Code

---

*This project was developed for educational purposes to practise Java programming and basic Object-Oriented Programming concepts.*
