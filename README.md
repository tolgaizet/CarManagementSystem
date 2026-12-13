# Car Management System

**University:** University of National and World Economy (UNWE)  
**Student:** Tolga Izet  
**Faculty Number:** 24180265  
**Group:** 199  
**Email:** tizet_24180265@unwe.bg

## Project Description

Car Management System is a desktop application developed using Java Swing and Microsoft SQL Server.

The application allows users to:
- View all cars stored in the database.
- Add new cars.
- Update existing car information.
- Delete cars.
- Search cars by brand or model.
- View vehicle statistics, including total vehicles and average price.

## Technologies Used

- Java 21
- Java Swing
- Microsoft SQL Server Express
- JDBC (Microsoft SQL Server Driver)
- Visual Studio Code

## Project Structure

- `src/` – Java source code.
- `lib/` – JDBC driver and SQL Server authentication library.
- `bin/` – Compiled Java classes.
- `.vscode/` – Visual Studio Code configuration.

## Database Configuration

The application uses a SQL Server database named `CarManagementDB`.

The connection is configured for a local SQL Server Express instance named `SQLEXPRESS`, using Windows Authentication.

The database and `Cars` table must be created in SQL Server before running the application.

## How to Run

1. Install Java JDK 21.
2. Install Microsoft SQL Server Express.
3. Create the `CarManagementDB` database and the required `Cars` table using `database.sql`.
4. Ensure the JDBC driver is available in the `lib` folder.
5. Open the project folder in Visual Studio Code.
6. Run the `App` class.

## Main Application

Main application entry point: `App.java` (class `App`).

## Author

Tolga Izet  
UNWE – Group 199  
Faculty Number: 24180265