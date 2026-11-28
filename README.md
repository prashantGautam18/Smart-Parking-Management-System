# Smart-Parking-Management-System
A Java console application for managing a parking lot, using MySQL to store parking data.

## Features
- Park a vehicle in an available slot
- Remove a vehicle and free up its slot
- View all parking slots and their status
- Store vehicle and slot data in a MySQL database

## Tech Stack
- Java (JDBC)
- MySQL
- Eclipse IDE

## Project Structure
src/parking/system/
├── MainClass.java       # Entry point and menu
├── ParkingSystem.java   # Core parking logic
├── ParkingSlot.java     # Parking slot model
├── Vehicle.java         # Vehicle model
└── DBConnection.java    # MySQL connection setup

## How to Run
1. Clone the repository:
   git clone https://github.com/prashantGautam18/Smart-Parking-Management-System.git
2. Create a MySQL database named parking_db.
3. Open DBConnection.java and replace your_password with your MySQL password.
4. Add the MySQL Connector/J JAR to the project's build path.
5. Run MainClass.java.

## Author
Prashant Gautam – [GitHub](https://github.com/prashantGautam18)
