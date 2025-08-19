# Spring Boot Learning Journey

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=Apache%20Maven&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![Apache Tomcat](https://img.shields.io/badge/Apache%20Tomcat-F8DC75?style=for-the-badge&logo=apache-tomcat&logoColor=black)
![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)


## About

This repository documents my hands-on learning journey with Spring Framework and Spring Boot. It contains a collection of small, focused projects that demonstrate various concepts and features of the Spring ecosystem. Each project is designed to explore specific aspects of Spring Boot development, from basic configurations to more advanced topics like security and data persistence.

**Note:** These projects are educational in nature and are not production-ready applications. They serve as practical examples and reference materials for understanding Spring Boot concepts.

## Tech Stack

- **Language:** Java 17+
- **Framework:** Spring Boot 3.x
- **Build Tool:** Maven
- **Data Layer:** Spring Data JPA, Hibernate
- **Web Layer:** Spring MVC, Thymeleaf
- **Database:** H2 (in-memory), MySQL
- **Testing:** Spring Boot Test

## Projects Overview

### Foundation & Basics
| Project              | Description                               | Key Concepts                                        |
|----------------------|-------------------------------------------|-----------------------------------------------------|
| `spring-boot-basics` | Introduction to Spring Boot fundamentals  | Auto-configuration, Application properties, Dependency injection|
| `standalone-app`     | Console-based Spring Boot application     | CommandLineRunner, Bean lifecycle                   |

### REST API Development
| Project              | Description                               | Key Concepts                                        |
|----------------------|-------------------------------------------|-----------------------------------------------------|
| `rest-api-basics`    | Simple REST endpoints with JSON responses | RestController, RequestMapping, ResponseEntity       |
| `crud-rest-api`      | Full CRUD operations via REST API         | HTTP methods, Path variables, Request body validation |

### Data Persistence
| Project               | Description                              | Key Concepts                                        |
|-----------------------|------------------------------------------|-----------------------------------------------------|
| `jpa-hibernate-crud`  | Database operations using JPA/Hibernate  | Entity mapping, Repository pattern and Query methods    |
| `data-relationships`  | Entity relationships and associations    | OneToMany, ManyToOne, JoinColumn                     |

### Web Applications
| Project              | Description                               | Key Concepts                                        |
|----------------------|-------------------------------------------|-----------------------------------------------------|
| `mvc-thymeleaf-app`  | Server-side rendered web application      | Model-View-Controller, Thymeleaf templates, Form handling |
| `web-crud-app`       | Complete web-based CRUD application       | Template integration, Form validation, Error handling |

### Authentication
| Project               | Description                              | Key Concepts                                        |
|-----------------------|------------------------------------------|-----------------------------------------------------|
| `basic-authentication`| User registration and login functionality| UserDetailsService, Password encoding, Session management|


## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- IDE (STS, IntelliJ IDEA, Eclipse, or VS Code)
- MySQL 8.0+

### Running a Project

1. **Clone the repository:**
   ```bash
   git clone https://github.com/arvindparaliya/springboot-learning.git
   cd spring-boot-learning
   ```

2. **Navigate to any project directory:**
   ```bash
   cd project-name
   ```

3. **Build and run using Maven:**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

   **Alternative - Run via IDE:**
   - Open the project in your IDE
   - Locate the main class (annotated with `@SpringBootApplication`)
   - Run the main method

4. **Access the application:**
   - Web applications: `http://localhost:8080` (I used 8081)
   - REST APIs: Test endpoints using Postman or curl
   - Console applications: Check terminal output

## Learning Goals

This repository aims to cover the following Spring Boot competencies:

- **Core Concepts:** Dependency injection, auto-configuration, application properties
- **Web Development:** REST APIs, MVC pattern, template engines
- **Data Access:** JPA/Hibernate, repository pattern, database integration
- **Security:** Simple-Authentication


## Contributing

This is a personal learning repository, but I welcome:
- **Suggestions** for improvements or additional topics to explore
- **Code reviews** and feedback on best practices
- **Issues** if you find bugs or have questions about implementations

Feel free to open an issue or reach out if you'd like to discuss any of these projects!

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

*This repository represents my continuous journey in mastering Spring Boot development. Each project builds upon previous knowledge while exploring new concepts and patterns.*
