# student-crud-FCAI# Student Registration — CRUD System

**Student:** Mohamed Esawy Mohamed
**ID:** 2431081

A Java Swing desktop application with a login window and a student
management dashboard supporting Add, Edit, Delete, and live Search.

## How to run

Requirements: JDK 17 or newer (developed and tested on JDK 21).

```bash
javac -d out src/studentregistration/*.java
java -cp out studentregistration.Main
```

In NetBeans: create a Java project, copy the `studentregistration`
package into Source Packages, and run `Main.java`.

## Login

- Username: `mohamed.esawy`
- Password: `2431081`

## Project structure

- `Main.java` — entry point, starts the login window on the EDT.
- `LoginFrame.java` — login window and credential check.
- `StudentDashboard.java` — table, search, side form, CRUD buttons.
- `StudentStore.java` — in-memory list of students and ID generation.
- `Student.java` — immutable student record.
