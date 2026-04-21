SmartLoad Optimization API

A Spring Boot microservice that computes the most profitable combination of shipments a truck can carry, while respecting operational constraints like weight, volume, route compatibility, and hazmat rules.

📌 Problem Overview
Given:

A truck with capacity constraints (weight & volume)
A list of shipment orders

The service returns:

The optimal set of orders
That maximizes total payout
While satisfying all constraints

Tech Stack
Java 17
Spring Boot
Maven
Docker

How to Run
Option 1: Using Docker (Recommended)
git clone <your-repo-link>
cd smartload-optimization-api
docker compose up --build

App will start at:
http://localhost:8080

Option 2: Run Locally
mvn clean package
mvn spring-boot:run

Approach
Used Bitmasking (2^n) to evaluate all possible order combinations
Ensured constraints:
Weight and volume limits
Route compatibility (same origin & destination)
Hazmat consistency
Valid pickup & delivery dates
Applied pruning to skip invalid combinations early
Used long for monetary values (cents) to avoid precision issues

Performance
Time Complexity: O(2^n × n)
Works efficiently for up to 20–22 orders
Meets required execution constraints (< 2 seconds)

Author
Bharti