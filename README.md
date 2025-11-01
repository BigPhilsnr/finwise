# FinWise - Financial Planning Application

A comprehensive Spring Boot application for personal financial management, featuring budget tracking, transaction management, investment portfolios, and financial goal setting.

## Features

- **User Authentication & Authorization**: JWT-based authentication with role-based access control
- **Budget Management**: Create and track monthly budgets by category
- **Transaction Tracking**: Record income and expenses with categorization
- **Investment Portfolios**: Manage investment portfolios and track performance
- **Financial Goals**: Set and monitor savings goals with target dates
- **RESTful API**: Complete REST API for all operations
- **H2 Database**: In-memory database with console access for development

## Technologies Used

- **Spring Boot 3.4.0**: Framework for building the application
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Data persistence
- **JWT (JJWT)**: Token-based authentication
- **H2 Database**: In-memory database
- **Maven**: Build and dependency management
- **Java 17**: Programming language

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd finwise
   ```

2. Build the application:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get JWT token

### Budgets
- `GET /api/budgets` - Get all budgets for authenticated user
- `POST /api/budgets` - Create a new budget
- `GET /api/budgets/{id}` - Get budget by ID
- `PUT /api/budgets/{id}` - Update budget
- `DELETE /api/budgets/{id}` - Delete budget

### Transactions
- `GET /api/transactions` - Get all transactions for authenticated user
- `POST /api/transactions` - Create a new transaction
- `GET /api/transactions/{id}` - Get transaction by ID
- `PUT /api/transactions/{id}` - Update transaction
- `DELETE /api/transactions/{id}` - Delete transaction

### Portfolios
- `GET /api/portfolios` - Get all portfolios for authenticated user
- `POST /api/portfolios` - Create a new portfolio
- `GET /api/portfolios/{id}` - Get portfolio by ID
- `PUT /api/portfolios/{id}` - Update portfolio
- `DELETE /api/portfolios/{id}` - Delete portfolio

### Goals
- `GET /api/goals` - Get all goals for authenticated user
- `POST /api/goals` - Create a new goal
- `GET /api/goals/{id}` - Get goal by ID
- `PUT /api/goals/{id}` - Update goal
- `DELETE /api/goals/{id}` - Delete goal

## Sample Data

The application loads sample data on startup including:
- Users: `john_doe` (USER) and `admin` (ADMIN)
- Budgets, transactions, portfolios, and goals for demonstration

## Database Console

Access the H2 console at: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:finwise`
- Username: `sa`
- Password: `password`

## Security

- JWT tokens are required for all protected endpoints
- Include the token in the Authorization header: `Bearer <token>`
- Admin role required for admin endpoints (if any)

## Testing the API

1. Register a new user or use sample user:
   ```bash
   curl -X POST http://localhost:8080/api/auth/login \
     -H "Content-Type: application/json" \
     -d '{"username":"john_doe","password":"password123"}'
   ```

2. Use the returned token for authenticated requests:
   ```bash
   curl -X GET http://localhost:8080/api/budgets \
     -H "Authorization: Bearer <your-token>"
   ```

## Project Structure

```
src/main/java/com/finwise/
├── controller/          # REST controllers
├── model/              # JPA entities
├── repository/         # Data repositories
├── service/            # Business logic services
├── security/           # Security configuration
└── config/             # Application configuration
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License.