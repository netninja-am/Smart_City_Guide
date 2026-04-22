<div align="center">

# 🏙️ Smart City Guide — Dehradun

*A comprehensive, full-stack digital platform designed to help users explore the scenic beauty and premier educational hubs of Dehradun, Uttarakhand.*

<br />

[![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://java.com)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Security](https://img.shields.io/badge/Spring_Security-7-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white)](https://spring.io/projects/spring-security)
[![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-HTML5-005C0F?style=for-the-badge&logo=Thymeleaf&logoColor=white)](https://www.thymeleaf.org/)

<br />

Built as a semester project for the **Object-Oriented Programming (CSE)** course, demonstrating advanced OOP principles through a real-world, production-ready web application.

---

</div>

## ✨ Key Features

*   **🗺️ Interactive Maps:** Deep Google Maps integration featuring 40 precise, verified GPS markers color-coded by category.
*   **🔍 Advanced Search:** Effortlessly search and filter tourist attractions and educational institutes with smooth paginated results.
*   **🔗 SEO-Friendly URLs:** Clean, descriptive URL slugs for location detail pages (e.g., `/tourism/robbers-cave-gucchupani`).
*   **🛡️ Robust Security:** Comprehensive Spring Security integration with Role-Based Access Control (Admin/User), CSRF protection, and Strict HTTPS headers.
*   **✉️ Password Recovery:** Secure, time-sensitive token-based forgotten password flow via SMTP.
*   **⚙️ Admin Dashboard:** Fully featured control panel with complete CRUD operations, image file uploads, and paginated data tables.
*   **🎨 Stunning UI:** Modern, responsive glassmorphic design architecture utilizing custom CSS, SVGs, and viewport scaling.
*   **🧪 Reliable Architecture:** 17 isolated JUnit 5 unit tests verifying service layer integrity.

---

## 🏗️ Technical Architecture

<details>
<summary><b>Click to expand Project Structure</b></summary>

```text
src/
└── main/
    ├── java/com/smartcity/smartcityguide/
    │   ├── config/       # SecurityConfig, WebConfig (File uploads)
    │   ├── controller/   # MVC + REST + Auth + Admin controllers
    │   ├── exception/    # ResourceNotFoundException, GlobalExceptionHandler
    │   ├── model/        # User, Role, TouristPlace, Institute Entities
    │   ├── repository/   # Spring Data JPA repositories
    │   ├── service/      # Core business logic and file storage services
    │   └── util/         # SlugUtils for URL generation
    │
    └── resources/
        ├── templates/    # Dynamic Thymeleaf HTML templates
        ├── static/css/   # Custom UI stylesheets
        ├── application.properties
        └── data.sql      # Seed data injection
```
</details>

### Core OOP Concepts Demonstrated
1.  **Encapsulation:** All entity fields are isolated with strict `private` access modifiers and managed via getters/setters.
2.  **Abstraction:** The `Service` layer completely abstracts database access complexities from the `Controller` layer.
3.  **Inheritance:** Data repositories inherit robust standard methods from `JpaRepository`.
4.  **Polymorphism:** `UserDetailsService` implementation for dynamic authentication resolution.
5.  **MVC Pattern:** Clean architectural separation of Data (Model), UI (View), and Request Handlers (Controller).
6.  **Dependency Injection:** Spring IoC container actively manages all component lifecycles.

---

## 🚀 Setup & Installation

Follow these steps to run the project locally on your machine.

**1. Clone the repository**
```bash
git clone https://github.com/netninja-am/Smart_City_Guide.git
cd Smart_City_Guide
```

**2. Database Configuration**
Create a new MySQL database for the application to use:
```sql
CREATE DATABASE smartcity;
```

**3. Configure Environment Variables**
Create a new file named `application-local.properties` in `src/main/resources/`. This file is officially `.gitignore`'d to protect your credentials. Add the following to it:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smartcity
spring.datasource.username=root
spring.datasource.password=your_password

# Required for Interactive Map
google.maps.api.key=YOUR_GOOGLE_MAPS_API_KEY

# Optional: Required for Forgot Password functionality
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
```

**4. Run the Application**
Launch the Spring Boot framework via IntelliJ IDEA or Maven. The application will automatically execute `data.sql` on the first startup to seed the 40 real-world Dehradun locations.

Navigate to `http://localhost:8080` to experience the guide.

> **Note:** A default administrative account is generated automatically on the very first application startup. Check the console logs or `AdminUserInitializer.java` for details.

---

## 📅 Development Timeline

| Week | Development Milestone Focus |
| :---: | :--- |
| **1** | Project initialization, Spring Initializr setup, and core UML architectural design. |
| **2** | Implementation of JPA entities, MySQL integration, and initial database seeding. |
| **3** | Construction of the Service layer, RESTful APIs, and global exception handling protocols. |
| **4** | Frontend development utilizing Thymeleaf templating, MVC controllers, and custom CSS styling. |
| **5** | Integration of Google Maps API featuring live entity coordinate plotting. |
| **6** | Deployment of Spring Security infrastructure: Login, Registration, and Password Reset. |
| **7** | Development of complex database search and categorical filtering systems. |
| **8** | Implementation of individual user profiles with credential updating capabilities. |
| **9** | Construction of the secure Admin Panel with full administrative CRUD capabilities. |
| **10** | Hardening of Role-Based Access Control and advanced user state management. |
| **11** | Implementation of automated verification via JUnit 5. |
| **12** | Aesthetic UI polishing, customized error pages, and rigorous QA. |
| **13** | **Production Hardening:** Paginated queries, SEO Slugs, Multipart File Uploads, and CSP Security Headers. |

---

<div align="center">

### 👨‍💻 Developed By

**Arnav Mittal**  
*Object-Oriented Programming (CSE)*  
**UPES (University of Petroleum & Energy Studies)**  
[GitHub Profile](https://github.com/netninja-am)

</div>
