# 📄 Distributed Log File Aggregator

A Java 21 console-based application that simulates a **Distributed Log Aggregator** using **K-Way Merge**. The application stores logs from multiple servers in separate JSON files using **Jackson** and merges them into a single chronological stream without performing a full sort.

---

## 🚀 Features

- Add log entries for multiple servers.
- Store logs in JSON files using Jackson.
- Automatically create the `logs` directory and JSON files.
- Merge pre-sorted server logs using an optimized **K-Way Merge Algorithm**.
- Display a unified chronological log stream.
- Menu-driven console application.
- Built with Java Collections Framework (`LinkedList` and `PriorityQueue`).

---

## 🛠 Technologies Used

- Java 21
- Maven
- Jackson Databind
- Jackson JavaTime Module
- Java Collections Framework
- OOP Concepts

---

## 📂 Project Structure

```
DistributedLogAggregator
│
├── logs
│   ├── server1.json
│   ├── server2.json
│   └── server3.json
│
├── src
│   └── main
│       └── java
│           └── org
│               └── example
│                   ├── Main.java
│                   ├── model
│                   │     └── LogEntry.java
│                   └── service
│                         ├── FileOperation.java
│                         ├── LogService.java
│                         └── LogAggregator.java
│
├── pom.xml
└── README.md
```

---

## 📋 Menu

```
=========================================
     DISTRIBUTED LOG AGGREGATOR
=========================================

1. Add Log Entry
2. Display Merged Logs
3. Exit
```

---

## 📌 Sample Input

### Server 1

```
10:00:01  User Login Request
10:05:30  UI Button Clicked
```

### Server 2

```
10:01:15  Payment Microservice Init
10:06:12  Payment Gateway Webhook Success
```

### Server 3

```
10:03:45  API Gateway Network Timeout Warning
```

---

## 📌 Sample Output

```
======================================================
           DISTRIBUTED LOG AGGREGATOR
======================================================

1.
Time    : 10:00:01
Server  : server1
Message : User Login Request

2.
Time    : 10:01:15
Server  : server2
Message : Payment Microservice Init

3.
Time    : 10:03:45
Server  : server3
Message : API Gateway Network Timeout Warning

4.
Time    : 10:05:30
Server  : server1
Message : UI Button Clicked

5.
Time    : 10:06:12
Server  : server2
Message : Payment Gateway Webhook Success

======================================================
Merge Completed Successfully
======================================================
```

---

## ⚙️ How It Works

1. User selects a server.
2. Enters a timestamp and log message.
3. The application stores the log in the corresponding JSON file.
4. Each server maintains its own chronologically sorted log stream.
5. The aggregator reads all server logs.
6. A **PriorityQueue (Min Heap)** performs an optimized **K-Way Merge** by always selecting the earliest timestamp.
7. The merged logs are displayed in chronological order.

---

## 📊 Algorithm Used

### K-Way Merge

- Each server maintains an individually sorted log stream.
- The application compares only the current head element from each stream.
- A `PriorityQueue` efficiently retrieves the earliest log entry.
- After processing one log, only that server's stream advances.

### Time Complexity

```
O(N log K)
```

Where:

- **N** = Total number of log entries
- **K** = Number of server streams

---

## 📚 Concepts Demonstrated

- Object-Oriented Programming
- Java Collections Framework
- LinkedList
- PriorityQueue
- K-Way Merge Algorithm
- JSON Serialization & Deserialization
- File Handling
- Exception Handling
- Maven Project Structure
- Java 21 Features

---

## 👨‍💻 Author

**Karthik M**

GitHub: https://github.com/karthikreddy552
