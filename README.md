# Basic Calculator Java
This is a basic calculator designed for beginners to learn the basics of Java

## Features
- Addition
- Subtraction
- Multiplication
- Division (with zero-division protection)
- Input validation
- Error handling

## Project Structure

basic-calculator-java/                    ← Racine du projet (repo GitHub)
│
├── .gitignore                            ← Fichiers à ignorer par Git
├── LICENSE                               ← Licence du projet
├── README.md                             ← Documentation
├── pom.xml                               ← Configuration Maven
│
├── src/                                  ← Code source
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── hermes/
│   │               └── Calculator.java ← Le code ici
│   └── test/
│       └── java/
│           └── com/
│               └── hermes/
│                   └── AppTest.java      ← Tests (à renommer plus tard)
│
└── target/                               ← Fichiers compilés (IGNORÉ par Git)
    └── (généré automatiquement)


## Requirements

- **Java** 17 or higher
- **Maven** 3.6 or higher
- A terminal or command prompt


## How to Run

### Clone the repository

git clone https://github.com/your-username/basic-calculator-java.git
cd basic-calculator-java


### Compile the project

mvn clean compile

### Run the calculator

mvn exec:java -Dexec.mainClass="com.hermes.Calculator"


## Purpose

This is a basic calculator designed for beginners to learn the basics of Java

