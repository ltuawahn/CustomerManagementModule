# Customer Management Module

## 1. Technology Used

- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Lombok
- Validation
- Postman

---

## 2. Database Configuration

Database name:

```sql
module_db
```

Update database configuration in:

```text
src/main/resources/application.properties
```

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/module_db
spring.datasource.username=tuananh
spring.datasource.password=
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8085
```
## 3. Run Project

Clone project:

```bash
git clone https://gitlab.com/tuananh/customer-module.git
```

Open project using IntelliJ IDEA.

Run application:

```bash
mvn spring-boot:run
```

Application will run at:

```text
http://localhost:8085
```
## 4. API List

| Method | API | Description |
|---|---|---|
| POST | /api/v1/customers | Create customer |
| GET | /api/v1/customers | Get customer list |
| GET | /api/v1/customers/{id} | Get customer  |
| PUT | /api/v1/customers/{id} | Update customer |
| DELETE | /api/v1/customers/{id} | Delete customer |
| POST | /api/v1/customers/search | Search customer |

---

## 5. Example Request/Response

### Create Customer

Request:

```json
{
  "customerCode": "C001",
  "customerName": "Nguyen Van A",
  "customerType": "INDIVIDUAL",
  "phoneNumber": "0123456789",
  "email": "a@gmail.com",
  "address": "Ha Noi",
  "status": 1
}
```

Response:

```json
{
  "data": {
    "customerId": 1,
    "customerCode": "C001",
    "customerName": "Nguyen Van A"
  },
  "message": "Create customer successfully",
  "status": true,
  "success": true,
  "totalRecord": 1
}
```