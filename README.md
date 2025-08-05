# Simple Banking

A simple banking API built with Kotlin and Spring Boot.

---

## Features

- Account creation
- Account Retrieval
- Deposits and transfers
- In-memory MongoDB for local development
- JSON bootstrap of initial data

---

## Tech Details

- Kotlin
- Spring Boot
- MongoDB (via [mongo-java-server](https://github.com/bwaldvogel/mongo-java-server))

---

## Getting Started

### Prerequisites

- Java 17+
- Gradle
- Git

#### Optional Java Version Management with [**jenv**](https://www.jenv.be/)

This project leverages **Java 17.0.15**.

#### Setting Up Java 17.0.15 with jenv

1. **Install Java 17.0.15**  
   Use your preferred method (SDKMAN, manual download from Oracle/OpenJDK, Homebrew, etc.).

2. **Add Java to jenv**

```bash
jenv add /path/to/java-17.0.15
````
```bash
jenv local 17.0.15
```

## Starting App
```bash
gradlew bootRun
```

## API Endpoints (http://localhost:8080)

### `GET /accounts`

Returns a list of all accounts.

**Response:**

```json
[
  {
    "id": "account1",
    "balance": 1000.00
  },
  {
    "id": "account2",
    "balance": 500.00
  }
]
```

### `GET /accounts/{id}`
Returns a single account by ID.

**Response:**

```json
{
  "id": "account1",
  "balance": 1000.00
}

```
### `POST /accounts`
Creates a new account.

Request Body:

```json
{
  "id": "account3",
  "balance": 0.00
}

```

**Response:**
`true|false`

### `POST /accounts/deposits`
Deposit funds into an account.

Request Body:

```json
{
  "accountId": "account1",
  "amount": 250.50
}
```

**Response:**
`true|false`

### `POST /accounts/transfers`
Transfer funds from one account to another.

Request Body:

```json
{
  "fromAccountId": "account1",
  "toAccountId": "account2",
  "amount": 100.00
}

```

**Response:**
`true|false`