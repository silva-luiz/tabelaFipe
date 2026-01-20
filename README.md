# FIPE Vehicle Lookup API (Study Project)

## Overview

This project is a **Spring-based application** developed for **study and learning purposes only**.  
Its main goal is to practice backend development concepts such as REST API consumption, data mapping, and layered architecture using Java and Spring.

The application integrates with the **FIPE API** to retrieve vehicle information based on user-selected criteria, such as vehicle type, brand, model, and year.

---

## Features

- Search vehicles by **type**
    - Car
    - Motorcycle
    - Truck
- Search vehicles by **brand**
- Search vehicles by **model**
- Search vehicles by **year**
- Retrieve **main vehicle information**, including pricing and identification details, from the FIPE table

---

## Technologies Used

- Java 17 (or later)
- Spring Framework
- Spring Boot
- Jackson (JSON serialization/deserialization)
- Maven
- External FIPE API

---

## Project Structure

The project follows a layered architecture for better organization and maintainability:

src/main/java
└── br.com.luiz.tabelaFipe
    ├── model # Domain models and DTOs
    ├── service # API client and JSON converters (with Jackson)
    └── principal # Spring Boot main class

---

## How the Application Works

1. The user selects the **vehicle type** (car, motorcycle, or truck).
2. The application fetches and displays available **brands**.
3. After selecting a brand, the available **models** are retrieved.
4. The user selects a **model**, and then the available **years** are listed.
5. Finally, the application retrieves and displays the **detailed FIPE information** for the selected vehicle.

---

## Prerequisites

Before running the project, make sure you have the following installed:

- Java JDK 17 or higher
- Maven 3.8+
- Git

You can verify the installations with:

```bash
java -version
mvn -version
git --version
```

How to Run the Project Locally
1. Clone the repository:

```bash
git clone git@github.com:silva-luiz/tabelaFipe.git
```

2. Navigate to the project directory

```bash
cd tabelaFipe
```
3. Build the project

```bash
mvn clean install
```

4. Run the application

```bash
mvn spring-boot:run
```
> Alternatively, you can run it directly from your IDE by executing the main Spring Boot application class.

## Usage

Once the application is running, follow the instructions provided in the console (or API endpoints, if applicable) to:

- Choose a vehicle type
- Select a brand
- Select a model
- Select a year
- View the vehicle details retrieved from the FIPE table

## External API

This project consumes data from the public FIPE API:
[FIPE API](https://deividfortuna.github.io/fipe/)
- Provides vehicle pricing and identification data for the Brazilian market
- No authentication is required