# Amazon API Architecture

A backend RESTful API architecture engineered to simulate core e-commerce functionalities, built using Java and the Spring Boot framework. This project demonstrates robust API design patterns, dependency injection, and scalable microservice or modular monolithic architecture patterns.

## 🛠 Tech Stack & Tools
- **Language:** Java
- **Framework:** Spring Boot
- **Build Tool:** Maven
- **Static Analysis / Quality Gate:** Qodana

## 📁 Project Structure Overview

```text
├── src/                  # Application source code (Main and Test files)
│   ├── main/java         # Controllers, Services, Repositories, and Models
│   └── main/resources    # Application configurations (application.properties/yaml)
├── target/               # Compiled bytecode and packaged artifacts (JAR/WAR)
├── pom.xml               # Maven configuration file containing project dependencies
├── qodana.yaml           # Code quality platform settings for CI/CD checks
└── mvnw / mvnw.cmd       # Maven wrapper scripts for cross-platform execution
