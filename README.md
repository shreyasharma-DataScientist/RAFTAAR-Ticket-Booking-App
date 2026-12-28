# 🚆 RAFTAAR - IRCTC Train Booking System (CLI)

A console-based (CLI) railway ticket booking application built using **Core Java** and **Gradle**.

## ✨ Key Features
- **User Authentication:** User signup and secure login functionality.
- **Train Search:** Search available trains between source and destination stations.
- **Seat Booking & Cancellation:** View seat availability, book tickets, and cancel existing bookings.
- **Booking History:** Fetch and view user-specific booked tickets.

## 🧠 What I Learned
- **Object-Oriented Programming (OOP):** Applied encapsulation, abstraction, and clean service-layer architecture (`UserBookingService`, `TrainService`).
- **Build Automation:** Set up and managed project dependencies using **Gradle**.
- **Data Persistence & Serialization:** Worked with **Jackson** and local JSON files (`users.json`, `trains.json`) to store and retrieve data without an external database.
- **Java Streams & Collections:** Used Java 21 features, Streams API, and Collections for filtering trains and managing seat matrices.
- **Clean Code Practices:** Reduced boilerplate code using **Lombok** and handled exceptions gracefully.

## 🛠️ Tech Stack
- **Language:** Java 21
- **Build Tool:** Gradle
- **Libraries:** Jackson (JSON processing), Lombok
