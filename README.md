# Expense API

A RESTful API for managing personal expenses built with Spring Boot and MySQL.

## Features

- ✅ Create new expense records
- ✅ Retrieve all expenses
- ✅ Persistent storage with MySQL database
- ✅ RESTful API architecture
- ✅ JPA/Hibernate ORM

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.3**
- **Spring Data JPA**
- **MySQL 8.0+**
- **Maven**

## Project Structure

```
ExpenseAPI/
├── src/
│   ├── main/
│   │   ├── java/com/connorcampagna/ExpenseAPI/
│   │   │   ├── ExpenseApiApplication.java
│   │   │   ├── controller/
│   │   │   │   └── ExpenseController.java
│   │   │   ├── entity/
│   │   │   │   └── Expense.java
│   │   │   ├── repository/
│   │   │   │   └── ExpenseRepository.java
│   │   │   └── service/
│   │   │       └── ExpenseService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Prerequisites

Before running this application, ensure you have:

- Java 21 or higher installed
- MySQL 8.0+ installed and running
- Maven 3.6+ (or use the included Maven wrapper)

## Database Setup

1. Create a MySQL database:
```sql
CREATE DATABASE expensedb;
```

2. The application will automatically create the necessary tables on first run (Hibernate ddl-auto is set to `update`).

## Configuration

Create or update `src/main/resources/application.properties` with your database credentials

## Running the Application

### Using Maven Wrapper (Recommended)
```bash
./mvnw spring-boot:run
```

### Using Maven
```bash
mvn spring-boot:run
```

The API will start on `http://localhost:8080`

## API Endpoints

### Base URL
```
http://localhost:8080/api/expenses
```

### Endpoints

#### 1. Create a New Expense
- **Method:** `POST`
- **URL:** `/api/expenses`
- **Body:**
```json
{
  "description": "Coffee",
  "amount": 4.50,
  "category": "Food & Drink",
  "date": "2026-02-20"
}
```
- **Response:** Returns the created expense with generated ID

#### 2. Get All Expenses
- **Method:** `GET`
- **URL:** `/api/expenses`
- **Response:** Returns a list of all expenses
```json
[
  {
    "id": 1,
    "description": "Coffee",
    "amount": 4.50,
    "category": "Food & Drink",
    "date": "2026-02-20"
  }
]
```

## Expense Model

| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Auto-generated unique identifier |
| `description` | String | Description of the expense |
| `amount` | BigDecimal | Amount spent |
| `category` | String | Expense category (e.g., Food, Transport) |
| `date` | LocalDate | Date of the expense |

## Example cURL Commands

### Create an Expense
```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Lunch",
    "amount": 12.99,
    "category": "Food",
    "date": "2026-02-20"
  }'
```

### Get All Expenses
```bash
curl -X GET http://localhost:8080/api/expenses
```

## Building for Production

```bash
./mvnw clean package
```

The JAR file will be created in the `target/` directory.

## Contributing

Feel free to fork this project and submit pull requests for any improvements.

## License

This project is open source and available under the [MIT License](LICENSE).

## Author

Connor Campagna

