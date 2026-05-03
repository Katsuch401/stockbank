# Demo Bank Application

Spring Boot application built with Java 21 and Maven.

The application uses in-memory repositories, so no external database or other services are required.

## Project Structure

The application follows a standard layered Spring Boot structure under the base package:

~~~text
src/main/java/com/example/demo
├── controller
├── dto
├── exception
├── model
├── repository
├── service
└── DemoApplication.java
~~~

### Package Responsibilities

#### `controller`

Contains REST controllers. These classes expose HTTP endpoints and handle incoming requests.

#### `dto`

Contains Data Transfer Objects used for request and response bodies. DTOs keep the API contract separate from internal domain models.

#### `exception`

Contains custom exceptions and global exception handling logic. This package is responsible for returning consistent error responses.

#### `model`

Contains domain model classes that represent the main business entities of the application.

#### `repository`

Contains repository classes or interfaces responsible for data storage and retrieval. In this project, repositories are in-memory.

#### `service`

Contains business logic. Controllers delegate application operations to services instead of implementing business rules directly.

#### `DemoApplication.java`

The main Spring Boot entry point. It starts the application.

## Requirements

To run the application with Docker:

- Docker

For local development without Docker:

- Java 21 JDK
- Maven Wrapper included in this repository

## Running with Docker

The recommended way to run the application is through the provided startup scripts.

The application port is passed as a command parameter.

### Windows

From the project root, run:

~~~powershell
.\run.bat 8081
~~~

The application will be available at:

~~~text
http://localhost:8081
~~~

To run on a different port:

~~~powershell
.\run.bat 9090
~~~

Then open:

~~~text
http://localhost:9090
~~~

### Linux / macOS

From the project root, make the script executable once:

~~~bash
chmod +x run.sh
~~~

Then run:

~~~bash
./run.sh 8081
~~~

The application will be available at:

~~~text
http://localhost:8081
~~~

To run on a different port:

~~~bash
./run.sh 9090
~~~

Then open:

~~~text
http://localhost:9090
~~~

### Manual Docker Commands

Build the Docker image:

~~~bash
docker build -t spring-boot-app .
~~~

Run the application:

~~~bash
docker run --rm -e SERVER_PORT=8081 -p 8081:8081 spring-boot-app
~~~

The application will be available at:

~~~text
http://localhost:8081
~~~

To use another port:

~~~bash
docker run --rm -e SERVER_PORT=9090 -p 9090:9090 spring-boot-app
~~~

The application will be available at:

~~~text
http://localhost:9090
~~~

### Notes

- The application uses in-memory repositories.
- Data is lost when the application stops.
- No external database is required.
- The default application port is 8081.
- The port can be changed by passing it to run.bat or run.sh.
- Docker is the recommended way to run the application across Windows, Linux, macOS, x64, and arm64.

Also make sure your app has this in `application.properties`:

~~~properties
server.port=${SERVER_PORT:8081}
~~~

## API Testing with cURL

The examples below assume the application is running on:

~~~text
http://localhost:8081
~~~

To test another port, replace `8081` with the port used when starting the application.

### 1. Set Initial Bank Stock State

~~~bash
curl -i -X POST "http://localhost:8081/stocks" \
  -H "Content-Type: application/json" \
  -d '{
    "stocks": [
      {
        "name": "stock1",
        "quantity": 99
      },
      {
        "name": "stock2",
        "quantity": 1
      }
    ]
  }'
~~~

Expected result:

~~~text
HTTP/1.1 200
~~~

### 2. Get Current Bank Stock State

~~~bash
curl -i -X GET "http://localhost:8081/stocks"
~~~

Expected response example:

~~~json
{
  "stocks": [
    {
      "name": "stock1",
      "quantity": 99
    },
    {
      "name": "stock2",
      "quantity": 1
    }
  ]
}
~~~

### 3. Buy a Stock for a Wallet

If the wallet does not exist, this operation should create it.

~~~bash
curl -i -X POST "http://localhost:8081/wallets/wallet1/stocks/stock1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "buy"
  }'
~~~

Expected result:

~~~text
HTTP/1.1 200
~~~

After this operation:

- `wallet1` should contain `1` item of `stock1`
- the bank quantity for `stock1` should decrease by `1`
- the operation should be added to the audit log

### 4. Get Wallet State

~~~bash
curl -i -X GET "http://localhost:8081/wallets/wallet1"
~~~

Expected response example:

~~~json
{
  "id": "wallet1",
  "stocks": [
    {
      "name": "stock1",
      "quantity": 1
    }
  ]
}
~~~

### 5. Get Quantity of a Specific Stock in a Wallet

~~~bash
curl -i -X GET "http://localhost:8081/wallets/wallet1/stocks/stock1"
~~~

Expected response example:

~~~text
1
~~~

### 6. Buy the Same Stock Again

~~~bash
curl -i -X POST "http://localhost:8081/wallets/wallet1/stocks/stock1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "buy"
  }'
~~~

Expected result:

~~~text
HTTP/1.1 200
~~~

After this operation:

- `wallet1` should contain `2` items of `stock1`
- the bank quantity for `stock1` should decrease by another `1`

### 7. Sell a Stock from a Wallet

~~~bash
curl -i -X POST "http://localhost:8081/wallets/wallet1/stocks/stock1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "sell"
  }'
~~~

Expected result:

~~~text
HTTP/1.1 200
~~~

After this operation:

- `wallet1` should contain `1` item of `stock1`
- the bank quantity for `stock1` should increase by `1`
- the operation should be added to the audit log

### 8. Get Updated Wallet State

~~~bash
curl -i -X GET "http://localhost:8081/wallets/wallet1"
~~~

Expected response example:

~~~json
{
  "id": "wallet1",
  "stocks": [
    {
      "name": "stock1",
      "quantity": 1
    }
  ]
}
~~~

### 9. Get Updated Bank Stock State

~~~bash
curl -i -X GET "http://localhost:8081/stocks"
~~~

Expected response example:

~~~json
{
  "stocks": [
    {
      "name": "stock1",
      "quantity": 98
    },
    {
      "name": "stock2",
      "quantity": 1
    }
  ]
}
~~~

### 10. Get Audit Log

~~~bash
curl -i -X GET "http://localhost:8081/log"
~~~

Expected response example:

~~~json
{
  "log": [
    {
      "type": "buy",
      "wallet_id": "wallet1",
      "stock_name": "stock1"
    },
    {
      "type": "buy",
      "wallet_id": "wallet1",
      "stock_name": "stock1"
    },
    {
      "type": "sell",
      "wallet_id": "wallet1",
      "stock_name": "stock1"
    }
  ]
}
~~~

Only successful buy and sell operations should appear in the log.

## Error Case Tests

### 11. Buy a Stock That Does Not Exist

~~~bash
curl -i -X POST "http://localhost:8081/wallets/wallet1/stocks/unknown-stock" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "buy"
  }'
~~~

Expected result:

~~~text
HTTP/1.1 404
~~~

This operation should not be added to the audit log.

### 12. Sell a Stock That Does Not Exist

~~~bash
curl -i -X POST "http://localhost:8081/wallets/wallet1/stocks/unknown-stock" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "sell"
  }'
~~~

Expected result:

~~~text
HTTP/1.1 404
~~~

This operation should not be added to the audit log.

### 13. Buy a Stock When Bank Quantity Is Zero

First, set the bank state so `stock1` has quantity `0`:

~~~bash
curl -i -X POST "http://localhost:8081/stocks" \
  -H "Content-Type: application/json" \
  -d '{
    "stocks": [
      {
        "name": "stock1",
        "quantity": 0
      }
    ]
  }'
~~~

Then try to buy `stock1`:

~~~bash
curl -i -X POST "http://localhost:8081/wallets/wallet2/stocks/stock1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "buy"
  }'
~~~

Expected result:

~~~text
HTTP/1.1 400
~~~

This operation should not be added to the audit log.

### 14. Sell a Stock That Is Not in the Wallet

First, set the bank state:

~~~bash
curl -i -X POST "http://localhost:8081/stocks" \
  -H "Content-Type: application/json" \
  -d '{
    "stocks": [
      {
        "name": "stock1",
        "quantity": 10
      }
    ]
  }'
~~~

Then try to sell `stock1` from a wallet that does not own it:

~~~bash
curl -i -X POST "http://localhost:8081/wallets/wallet3/stocks/stock1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "sell"
  }'
~~~

Expected result:

~~~text
HTTP/1.1 400
~~~

This operation should not be added to the audit log.

### 15. Verify Failed Operations Are Not Logged

~~~bash
curl -i -X GET "http://localhost:8081/log"
~~~

Expected behavior:

~~~text
Only successful buy and sell operations should be present.
Failed 400 and 404 operations should not be present.
~~~

## Suggested Happy Path Test Sequence

Run these commands in order for a clean functional test.

### Step 1: Set Bank State

~~~bash
curl -i -X POST "http://localhost:8081/stocks" \
  -H "Content-Type: application/json" \
  -d '{
    "stocks": [
      {
        "name": "stock1",
        "quantity": 5
      },
      {
        "name": "stock2",
        "quantity": 2
      }
    ]
  }'
~~~

### Step 2: Buy stock1

~~~bash
curl -i -X POST "http://localhost:8081/wallets/test-wallet/stocks/stock1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "buy"
  }'
~~~

### Step 3: Buy stock2

~~~bash
curl -i -X POST "http://localhost:8081/wallets/test-wallet/stocks/stock2" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "buy"
  }'
~~~

### Step 4: Sell stock1

~~~bash
curl -i -X POST "http://localhost:8081/wallets/test-wallet/stocks/stock1" \
  -H "Content-Type: application/json" \
  -d '{
    "type": "sell"
  }'
~~~

### Step 5: Check Wallet

~~~bash
curl -i -X GET "http://localhost:8081/wallets/test-wallet"
~~~

Expected response example:

~~~json
{
  "id": "test-wallet",
  "stocks": [
    {
      "name": "stock2",
      "quantity": 1
    }
  ]
}
~~~

Depending on implementation, `stock1` may also be present with quantity `0`.

### Step 6: Check Bank

~~~bash
curl -i -X GET "http://localhost:8081/stocks"
~~~

Expected response example:

~~~json
{
  "stocks": [
    {
      "name": "stock1",
      "quantity": 5
    },
    {
      "name": "stock2",
      "quantity": 1
    }
  ]
}
~~~

### Step 7: Check Log

~~~bash
curl -i -X GET "http://localhost:8081/log"
~~~

Expected response example:

~~~json
{
  "log": [
    {
      "type": "buy",
      "wallet_id": "test-wallet",
      "stock_name": "stock1"
    },
    {
      "type": "buy",
      "wallet_id": "test-wallet",
      "stock_name": "stock2"
    },
    {
      "type": "sell",
      "wallet_id": "test-wallet",
      "stock_name": "stock1"
    }
  ]
}
~~~