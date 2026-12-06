# First Java CRUD REST API

**Student Name:** Stacey Mufaro Nyirenda  
**Student ID:** 73505

## 1. Application Description

This is a Java Spring Boot REST API application for managing customers.

Each customer has:
- ID
- First name
- Last name
- Email address

The application allows users to create, view, update, delete and search for customers.

## 2. Technologies Used

- Java
- Spring Boot
- Maven
- REST API
- JSON
- IntelliJ IDEA

## 3. Running the Application

1. Open the project in IntelliJ IDEA.
2. Open `FirstJavaCrudRestApplication.java`.
3. Click the green Run button.
4. Wait until the application starts successfully.
5. The application runs at:

`http://localhost:8080`

## 4. REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/customers` | Get all customers |
| GET | `/api/customers/{id}` | Get a customer by ID |
| POST | `/api/customers` | Create a new customer |
| PUT | `/api/customers/{id}` | Update a customer |
| DELETE | `/api/customers/{id}` | Delete a customer |
| GET | `/api/customers?name=John` | Search customers by name |
| GET | `/api/customers/statistics` | Get customer statistics |
| GET | `/api/info` | Get application information |

## 5. Example API Requests

### Create a customer

`POST http://localhost:8080/api/customers`

Request body:

```json
{
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com"
}
```

### Get all customers

`GET http://localhost:8080/api/customers`

### Get a customer by ID

`GET http://localhost:8080/api/customers/1`

### Update a customer

`PUT http://localhost:8080/api/customers/1`

### Delete a customer

`DELETE http://localhost:8080/api/customers/1`

### Search customers

`GET http://localhost:8080/api/customers?name=John`

## 6. Application Information

Endpoint:

`GET http://localhost:8080/api/info`

Example response:

```json
{
  "applicationName": "First-Java-CRUD-REST",
  "version": "1.0.0",
  "studentId": "73505"
}
```

## 7. Customer Statistics

Endpoint:

`GET http://localhost:8080/api/customers/statistics`

This endpoint returns:
- Total number of customers.
- Contributor student ID.

The total number of customers is calculated dynamically from the application data.

## 8. Testing

The REST API was tested using Windows PowerShell.

The following operations were tested:
- Creating customers.
- Retrieving all customers.
- Retrieving a customer by ID.
- Updating customers.
- Deleting customers.
- Filtering customers by name.
- Checking the statistics endpoint.
- Testing a customer ID that does not exist and receiving a 404 response.

Screenshots of the tests are available in the `doc` folder.

## 9. GitHub Pull Requests

**Partner's contribution to my repository:**  
https://github.com/vistula-team-project-73505/First-Java-CRUD-REST/pull/1

**My contribution to my partner's repository:**  
https://github.com/Victoria73927/First-Java-CRUD-REST-API-Extension/pull/1

## 10. Conclusion

This project demonstrates how to build and test a REST API using Java and Spring Boot. It provides customer management functionality and demonstrates HTTP methods, JSON data exchange and API testing.