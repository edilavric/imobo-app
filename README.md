# Real Estate Management System

A comprehensive real estate management platform built with Spring Boot and MySQL, featuring RESTful APIs for property listings, user management, and transaction processing.

## Technical Stack

- **Backend Framework:** Spring Boot 3.x
- **Database:** MySQL 8.0
- **ORM:** Hibernate/JPA
- **Build Tool:** Maven
- **Java Version:** 17+
- **Architecture:** RESTful API with MVC pattern

## Key Features

- User authentication and authorization with role-based access (Buyer/Seller)
- Complete CRUD operations for property management
- Transaction processing with automated balance management
- Comprehensive input validation and error handling
- Custom exception handling with proper HTTP status codes
- RESTful API endpoints following best practices

## Project Structure

```
src/main/java/com/example/proiect_awj/
├── controller/         # REST controllers for HTTP request handling
├── model/              # JPA entities and domain models
├── repository/         # Data access layer with JPA repositories
├── service/            # Business logic implementation
└── exception/          # Custom exceptions and global error handling
```

## API Documentation

### Authentication Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/utilizatori/inregistrare` | Register new user |
| POST | `/utilizatori/autentificare` | User authentication |

### Property Management Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/proprietati/` | Retrieve all properties |
| GET | `/proprietati/{id}` | Get property by ID |
| POST | `/proprietati/adaugare` | Create new property listing |
| PUT | `/proprietati/{id}/status` | Update property status |
| GET | `/proprietati/vanzator/{id}` | Get properties by seller ID |

### Transaction Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/tranzactii/efectuare` | Process new transaction |
| GET | `/tranzactii/` | Retrieve all transactions |
| GET | `/tranzactii/cumparator/{id}` | Get buyer's purchase history |

## Installation and Setup

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

### Database Configuration

1. Create MySQL database:
```sql
CREATE DATABASE imobiliare;
```

2. Configure database connection in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/imobiliare
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

### Running the Application

1. Clone the repository:
```bash
git clone https://github.com/[username]/real-estate-management.git
cd real-estate-management
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will be available at `http://localhost:8080`

## Data Models

### User Entity
- ID (Auto-generated)
- Username (Unique, 3-20 characters)
- Password (Minimum 6 characters)
- Role (CUMPARATOR/VANZATOR)
- Balance (Decimal)

### Property Entity
- ID (Auto-generated)
- Type (Maximum 50 characters)
- Surface Area (Decimal)
- Location (Maximum 100 characters)
- Price (Decimal)
- Phone Number (10 digits)
- Seller (Foreign key to User)
- Status (DISPONIBIL/VANDUT)

### Transaction Entity
- ID (Auto-generated)
- Property (Foreign key)
- Buyer (Foreign key to User)
- Seller (Foreign key to User)
- Price (Decimal)
- Transaction Date (Timestamp)

## Business Logic Implementation

### Transaction Processing
- Validates buyer's available balance before transaction
- Updates buyer and seller balances automatically
- Changes property status to SOLD upon successful transaction
- Maintains transaction history for audit purposes

### Validation Rules
- Username uniqueness check
- Password strength requirements (minimum 6 characters)
- Phone number format validation (10 digits)
- Positive value validation for prices and surface areas
- Balance sufficiency check for transactions
- Property availability verification

## Error Handling

The application implements comprehensive error handling:
- Custom `ValidationException` for business logic violations
- Global exception handler with `@ControllerAdvice`
- Proper HTTP status codes for different error scenarios
- Detailed error messages for debugging

## Sample API Requests

### User Registration
```bash
curl -X POST "http://localhost:8080/utilizatori/inregistrare" \
  -d "numeUtilizator=john_doe&parola=secure123&rol=CUMPARATOR&balantaInitiala=100000"
```

### Create Property Listing
```bash
curl -X POST "http://localhost:8080/proprietati/adaugare" \
  -H "Content-Type: application/json" \
  -d '{
    "tip": "Apartment",
    "suprafata": 75.5,
    "locatie": "Downtown District",
    "pret": 150000,
    "telefon": "0712345678",
    "vanzator": {"id": 1}
  }'
```

### Execute Transaction
```bash
curl -X POST "http://localhost:8080/tranzactii/efectuare" \
  -d "idCumparator=2&idVanzator=1&idProprietate=1"
```

## Testing

The application includes:
- Service layer unit tests
- Repository layer integration tests
- Controller layer tests with MockMvc
- Validation testing for all business rules

Run tests with:
```bash
mvn test
```

## Performance Considerations

- Lazy loading implemented for entity relationships
- Database indexing on frequently queried columns
- Connection pooling configured with HikariCP
- Query optimization using JPA criteria queries

## Security Notes

- Passwords should be encrypted using BCrypt (planned enhancement)
- SQL injection prevention through parameterized queries
- Input validation on all user-submitted data
- CORS configuration for frontend integration

## Future Enhancements

- JWT-based authentication implementation
- Advanced search and filtering capabilities
- Image upload for property listings
- Email notifications for transactions
- Property viewing appointment system
- Analytics dashboard for sellers

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/NewFeature`)
3. Commit changes (`git commit -m 'Add NewFeature'`)
4. Push to branch (`git push origin feature/NewFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contact

For questions or suggestions regarding this project, please open an issue in the GitHub repository.
Email: lavricgeorge2016@gmail.com
