# i2i-Academy-ApacheIgnite-1

This project demonstrates a distributed, in-memory data management solution using **Apache Ignite 3**. It implements a modern Java Thin Client application that connects to a single-node Apache Ignite cluster deployed via Docker to perform dynamic data operations, usage simulations, and advanced querying.

##  Features
* **Distributed Table Architecture:** Dynamically drops and recreates the relational `Subscriber` schema on every application startup.
* **Modern Thin Client API:** Leverages `IgniteClient.builder()` for efficient, lightweight network communication.
* **Database-Level Integrity:** Explicitly enforces relational standards with unique Primary Key (`customerId`) constraints.
* **Automated Data Simulation:** Populates initial baseline subscriber metrics and executes real-time randomized usage updates (`UPDATE` operations) across multiple telecom tracking variables.

---

## 🛠️ Tech Stack & Prerequisites
* **Java:** JDK 17 or higher
* **Database Engine:** Apache Ignite 3.0.0 (Deployed via Docker)
* **Build Tool:** Maven
* **Core Libraries:** Ignite Client 3, Lombok, Jackson

---

## 🐳 Environment Setup (Docker Deployment)

1. **Pull and Run the Apache Ignite 3 Container:**
   ```bash
   docker run --name local-ignite -p 10800:10800 -p 10300:10300 apacheignite/ignite:3.0.0 --node-name=node1
Initialize the Cluster Management Group (CMG):
On Windows PowerShell, trigger the REST API to initialize the cluster:

PowerShell
Invoke-RestMethod -Uri "http://localhost:10300/management/v1/cluster/init" -Method Post -ContentType "application/json" -Body '{"clusterName":"myCluster","metaStorageNodeNames":["node1"],"cmgNodes":["node1"]}'
💻 Project Structure & Data Model
The application models telecom subscribers using the Subscriber schema:

customerId (Integer) — Primary Key

dataUsage (Integer) — Internet consumption tracks in MB/GB

smsUsage (Integer) — Sent SMS counter

callUsage (Integer) — Voice calls tracked in minutes

 How to Run the Application
Ensure your Docker container is up and the cluster is initialized.

Open the project in your IDE (e.g., IntelliJ IDEA).

Navigate to src/main/java/IgniteApp.java.

Run the main method.

Expected Console Output Example
Plaintext
Successfully Connected to Apache Ignite

==================== CONSOLE VERIFICATION (CURRENT STATUS) ====================

Abone No: 1 | Data: 150 MB | SMS: 15 Adet | Konuşma: 247 Dk

Abone No: 2 | Data: 324 MB | SMS: 13 Adet | Konuşma: 292 Dk

Abone No: 3 | Data: 365 MB | SMS: 98 Adet | Konuşma: 244 Dk
...