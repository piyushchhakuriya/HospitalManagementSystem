# Advanced Hospital Management System (Java)
## What
Console-based Java project demonstrating multiple data structures (no HashMap):
- PriorityQueue, Queue, ArrayList, LinkedList, Stack, Binary Search Tree (BST)
- Modules: Patient, Doctor, Hospital, Pharmacy (BST), Billing (Stack), Appointment (Min-Heap)
- Suitable for resume/demo and further extension (GUI, DB, REST API)

## How to run (VS Code)
1. Install Java Development Kit (JDK 17+ recommended) and Java extension in VS Code.
2. Open the project folder in VS Code.
3. Build:
   ```
   javac -d out -sourcepath src src/hospital/Main.java
   ```
4. Run:
   ```
   java -cp out hospital.Main
   ```
## Quick usage
- The console menu provides options to add patients, assign to doctors, manage pharmacy, billing, appointments.
- Example: add patient: `1` then enter `4 John 0 false` to add id=4, name=John, severity=0, normal patient.

## Notes
- This project purposefully avoids HashMap (uses ArrayList + linear search) as requested.
- You can extend by adding persistence (files/DB) and GUI (JavaFX) or expose as REST (Spring Boot).
