# RMI Calculator Application

A simple calculator application developed using **Java RMI (Remote Method Invocation)**. It allows a client to perform arithmetic operations by invoking methods remotely on a server.

## Features

- Remote addition.
- Remote subtraction.
- Remote multiplication.
- Remote division.
- Handles division by zero.
- Uses Java RMI for communication between the client and server.

## Technologies Used

- Java
- Java RMI
- Remote Interfaces
- TCP/IP

## Project Structure

```text
RMICalculator/
│
├── src/
│   ├── CalculatorInterface.java
│   ├── CalculatorImplementation.java
│   ├── CalculatorServer.java
│   └── CalculatorClient.java
│
├── README.md
└── .gitignore
```

## Requirements

- Java Development Kit (JDK) installed.
- Java and `javac` configured in your system PATH.
- Windows, Linux, or macOS.

**Note:** A JRE alone is not sufficient. You need a JDK to compile the source files.

## How to Run

### 1. Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
```

Navigate into the project directory:

```bash
cd RMICalculator
```

### 2. Compile the Project

Create an output directory:

```bash
mkdir out
```

Compile all Java source files:

```bash
javac -d out src/*.java
```

For Windows PowerShell, you can also use:

```powershell
javac -d out src\*.java
```

### 3. Start the RMI Server

Run:

```bash
java -cp out CalculatorServer
```

The server will:
- Create an RMI Registry on port `1099`.
- Create the calculator implementation.
- Register the remote calculator service.

**Keep the server terminal running.**

### 4. Start the RMI Client

Open another terminal in the same project directory and run:

```bash
java -cp out CalculatorClient
```

The client will connect to the RMI server and display the calculator menu.

### 5. Perform Calculations

Choose an arithmetic operation from the displayed menu:

1. Addition
2. Subtraction
3. Multiplication
4. Division

Enter the required numbers, and the result will be returned from the remote server.

## Important Notes

- Always start the server before the client.
- The default RMI Registry port is `1099`.
- Both applications should use the same server address.
- The default configuration is intended for running the client and server on the same computer.
- The `out/` directory contains compiled files and does not need to be uploaded to GitHub.
