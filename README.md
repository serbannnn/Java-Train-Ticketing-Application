# Java Train Ticketing Application

# First Thoughts

First of all, I wanted to focus on the core programming concepts instead of relying on frameworks or unnecessary abstractions.

The goal of the project was not to build a production-level railway platform, but to create a clean and understandable application that demonstrates:

* object-oriented design;
* algorithms and problem solving;
* persistence;
* separation between layers;
* practical backend development concepts.

I intentionally kept the project console-based because:

* it makes the logic easier to test and explain;
* the focus stays on the actual backend implementation instead of UI complexity;
* it keeps the architecture simple and readable.

For persistence, I chose Java serialization instead of a database because:

* the assignment did not require SQL;
* serialization is lightweight and easy to integrate;
* data still persists after restarting the application.

I also implemented a generic repository in order to avoid duplicated CRUD logic between repositories.

I tried to keep the code as simple, modular, and readable as possible so that every component can be explained clearly.

---

# Main Features

## Customer Features

* Register customer account
* Login using email
* Search routes between stations
* Book train tickets
* View booked tickets
* Receive simulated email notifications

## Administrator Features

* Add / update / delete trains
* Add / update / delete schedules
* Add stations
* View bookings and occupancy
* Report train delays
* Notify affected customers

---

# Technologies Used

* Java
* Object-Oriented Programming
* Java Collections
* BFS Algorithm
* Java Serialization
* File I/O
* Console-based UI

---

# Project Structure

I decided to organize the project using a classic layered structure because it keeps responsibilities separated and makes the application easier to understand and extend.

```text
org.example
│
├── model
├── repository
├── service
├── util
└── app
```

## model

Contains the main entities used by the application:

* Train
* Station
* Schedule
* ScheduleStop
* Customer
* Ticket
* TicketPart

These classes represent the railway system domain and mostly contain data-related logic.

---

## repository

Responsible for storing and retrieving application data.

Repositories use:
* `HashMap<String, T>`
* generic repository pattern
* Java serialization

Each repository extends `GenericRepository`, which centralizes:
* CRUD operations;
* serialization logic;
* common repository behavior.

This helped reduce duplicated code while still keeping the implementation simple and easy to follow.

Examples:
* `TrainRepository`
* `TicketRepository`
* `CustomerRepository`

---

## service

Contains the main business logic of the application.

Examples:
* route finding;
* booking validation;
* overbooking prevention;
* notifications;
* train and schedule management.

I intentionally separated the business logic from the UI layer so the application remains modular and easier to maintain.

---

## util

Contains utility/helper classes such as:
* ID generation;
* serialization service;
* email simulation.

---

## app

Contains the console UI layer:
* Main
* ConsoleUI
* CustomerMenu
* AdminMenu

The menu classes only handle user interaction and delegate the actual logic to the service layer.

---

# How to Run

## Requirements

* Java 17+
* IntelliJ IDEA or another Java IDE

## Steps

1. Open the project in IntelliJ.
2. Run:

```text
org.example.app.Main
```

3. The application starts in console mode.

---

# Main Menu Example

## Input

```text
1
```

## Output

```text
==================================================
Train Ticketing System
==================================================
1. Customer
2. Administrator
0. Exit
```

---

# Customer Workflow Example

## Register Customer

### Input

```text
2
John Doe
john@gmail.com
```

### Output

```text
[SUCCESS] Customer registered. ID: C-001
```

---

# Route Search Example

## Input

```text
Departure station: Bucuresti Nord
Arrival station: Cluj-Napoca
```

## Output

```text
Found routes:

Route 1:
IR 1531: Bucuresti Nord (06:00)
-> Cluj-Napoca (14:00)
```

---

# Ticket Booking Example

## Input

```text
Select route number: 1
```

## Output

```text
[SUCCESS] Ticket booked. ID: TK-001
```

---

# View Tickets Example

## Output

```text
Ticket: TK-001
Booked at: 2025-09-01T10:30

IR 1531:
Bucuresti Nord (06:00)
-> Cluj-Napoca (14:00)
```

---

# Route Finding Algorithm

For route discovery, I implemented a BFS (Breadth-First Search) algorithm.

I chose BFS because it naturally explores routes with fewer train transfers first, which makes sense for a railway system.

The algorithm works using a queue of search states.

Each search state stores:
* the current station;
* the current arrival time;
* the route constructed so far;
* the schedules already used.

Example BFS state:

```text
Current station: Brasov
Arrival time: 11:00

Current route:
    Bucuresti -> Ploiesti
    Ploiesti -> Brasov

Used schedules:
    SCH-001
```

The algorithm:
1. starts from the departure station;
2. checks all schedules passing through the current station;
3. verifies that the train can still be boarded based on time;
4. creates new route segments;
5. pushes the new states into the queue.

I also limited the number of transfers to avoid unrealistic routes and infinite exploration.

In order to prevent loops, used schedules are stored inside a `Set`.

At the end, routes are sorted:
* first by number of transfers;
* then by arrival time.

This allows the shortest and most practical routes to appear first.

---

# Overbooking Prevention

One of the most important parts of the project was the anti-overbooking logic.

A simple implementation that only counts the total number of tickets would not work correctly for train systems because passengers may leave the train before the final station.

For example:

```text
Passenger A:
Bucuresti -> Brasov

Passenger B:
Brasov -> Cluj
```

These passengers can use the same seat because they travel on different train segments.

Because of this, I implemented occupancy checking per train leg.

A train leg represents the route between two consecutive stations.

Example:

```text
Bucuresti -> Ploiesti
Ploiesti -> Brasov
Brasov -> Sighisoara
```

When a booking request is made:
1. the application finds the schedule;
2. determines the boarding and arrival station indexes;
3. iterates through every leg between them;
4. counts how many passengers already occupy that leg;
5. compares occupancy against train capacity.

If any leg is already full:

```text
occupancy >= capacity
```

the booking is rejected.

The occupancy calculation is implemented by checking whether an existing ticket overlaps the current leg:

```text
segmentStart <= legIndex < segmentEnd
```

This allows multiple passengers to correctly share the same train while respecting capacity constraints.

---

# Administrator Workflow Example

## Add Train

### Input

```text
Train name: IR 2001
Capacity: 180
```

### Output

```text
[SUCCESS] Train added: TR-009
```

---

# Add Schedule Example

## Input

```text
Train ID: TR-009
Number of stops: 2
```

## Output

```text
[SUCCESS] Schedule added: SCH-009
```

---

# View Bookings Example

## Output

```text
Schedule: SCH-001
Train: IR 1531

Bucuresti Nord -> Ploiesti : 2/200 seats booked
Ploiesti -> Brasov : 2/200 seats booked
```

---

# Delay Notification Example

## Output

```text
[SUCCESS] Customers notified: 3
```

---

# Persistence

The application uses Java serialization for persistence.

Data is automatically saved inside:

```text
/data
```

Files:
* customers.dat
* trains.dat
* stations.dat
* schedules.dat
* tickets.dat

Data remains available after restarting the application.

---

# Conclusion

This project helped me practice:

* object-oriented programming;
* layered application architecture;
* graph traversal using BFS;
* Java serialization;
* practical backend design.

I focused on building a clean and understandable application instead of overengineering the solution.

The project demonstrates both algorithmic thinking and practical Java backend development concepts.