---

```markdown
# ✈️ Travel Booking Platform

## 📖 Overview
The **Travel Booking Platform** is a Java Spring Boot application that allows users to **search** and **book** flights, hotels, and rental cars via a REST API.
It integrates with the **Expedia Partner API** to retrieve real-time availability and pricing data.

The system uses **MySQL** for persistent storage of bookings and user data and includes **unit and integration tests** with **>80% code coverage** enforced by JaCoCo.

---

## 🚀 Features
- **Flight Search** — filter by origin, destination, dates, passengers.
- **Hotel Search** — filter by location, dates, star rating.
- **Rental Car Search** — filter by car type, location, dates.
- **Bookings** — create and retrieve bookings stored in MySQL.
- **Expedia API Integration** — fetch live travel data.
- **Validation & Error Handling** — clean error responses and input validation.
- **OpenAPI/Swagger Docs** — interactive API documentation.
- **Tests & Coverage** — JUnit 5, Mockito, and JaCoCo to ensure reliability.

---

## 🛠 Tech Stack
- **Java 17**
- **Spring Boot 3**
    - Spring Web (REST)
    - Spring Data JPA (persistence)
    - Spring Validation (input validation)
- **MySQL 8** (production)
- **H2 Database** (testing)
- **Lombok** (reduce boilerplate)
- **MapStruct** (DTO mapping)
- **JUnit 5** + **Mockito** (testing)
- **JaCoCo** (code coverage)
- **Swagger/OpenAPI** (API documentation)
- **Apache HttpClient** (Expedia API calls)

---

## 📂 Project Structure
```
src/
├── main/
│   ├── java/com/example/travelbooking
│   │   ├── controller/       # REST endpoints
│   │   ├── service/          # Business logic
│   │   ├── client/           # Expedia client
│   │   ├── model/            # Entities
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── mapper/           # MapStruct mappers
│   │   ├── repository/       # JPA repositories
│   │   ├── exception/        # Global error handling
│   │   └── TravelBookingPlatformApplication.java
│   └── resources/
│       ├── application.properties
│       └── static/
└── test/
    ├── java/com/example/travelbooking  # Unit & integration tests
    └── resources/application-test.properties
```

---

## ⚙️ Prerequisites
Before running, make sure you have:

- Java **17+**
- Maven **3.8.1+**
- MySQL **8+**
- (Optional) Docker, if you want to run MySQL in a container

---

## 📦 Setup Instructions

### **1️⃣ Clone the repo**
```bash
git clone https://github.com/your-username/travel-booking-platform.git
cd travel-booking-platform
```

### **2️⃣ Configure MySQL**
Create a database in MySQL:
```sql
CREATE DATABASE travel_booking;
```

Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/travel_booking?useSSL=false&serverTimezone=UTC
spring.datasource.username=your_mysql_user
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### **3️⃣ (Optional) Run MySQL via Docker**
```bash
docker run --name mysql-travel \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=travel_booking \
  -p 3306:3306 \
  -d mysql:8
```

---

### **4️⃣ Build the project**
```bash
mvn clean install
```

---

### **5️⃣ Run the application**
```bash
mvn spring-boot:run
```

The API will be available at:
**http://localhost:8080**

Swagger docs:
**http://localhost:8080/swagger-ui.html**

---

## 🧪 Running Tests
Use:
```bash
mvn test
```
This will:
- Run **unit + integration tests** using H2 in-memory DB
- Enforce JaCoCo **80%+ coverage** threshold
- Generate coverage report at:
```
target/site/jacoco/index.html
```

---

## 🔑 Expedia API Configuration
To integrate with Expedia Partner API:
1. Sign up at: [https://developers.expediagroup.com/](https://developers.expediagroup.com/)
2. Obtain your API **key** and **secret**.
3. Set them in your `application.properties`:
```properties
expedia.api.base-url=https://test.ean.com
expedia.api.key=YOUR_KEY
expedia.api.secret=YOUR_SECRET
```

---

## 📌 Example API Usage

### **Search Flights**
```bash
curl "http://localhost:8080/api/flights/search?origin=NYC&destination=LON&startDate=2025-09-01&endDate=2025-09-15&passengers=2"
```

### **Create Booking**
```bash
curl -X POST http://localhost:8080/api/bookings \
-H "Content-Type: application/json" \
-d '{
  "type": "FLIGHT",
  "itemId": "FL123",
  "userId": "user1",
  "totalAmount": 500.0,
  "currency": "USD"
}'
```

---

## 📄 License
This project is for educational and demonstration purposes.
No warranty is provided. Use it at your own risk.

---
```

---
- Was it easy to complete the task using AI?  
In general, yes, on the last bit for the testing, it seemed like it had a hard time fixing an error that came from many steps away, also included some unsused imports in many classes
- How long did task take you to complete? (Please be honest, we need it to gather anonymized statistics)   
close to 3 hours
- Was the code ready to run after generation? What did you have to change to make it usable?  
Most of it was ready, the plan that the LLM generated for the app creation played a little bit of a trick on itself, because it generated service and controller layers before dtos, again. Testing was fine except for an error on a mapper
- Which challenges did you face during completion of the task?  
at the end the testing was faulty, it took some iterations to fix it
- Which specific prompts you learned as a good practice to complete the task?  
pasting the whole stack track was a good option for the LLM to fin what the error was