# Society Management System - Backend

A comprehensive Spring Boot backend application for managing society/apartment complex operations including user management, apartment management, amenity bookings, billing, maintenance tickets, notices, and visitor management.

## Features

### 🔐 Authentication & Authorization
- JWT-based authentication
- Role-based access control (Admin, Manager, Resident)
- Password encryption with BCrypt
- Session management

### 🏠 Apartment Management
- Tower and apartment CRUD operations
- Apartment status tracking (Occupied, Vacant, Maintenance)
- Owner and tenant assignment
- Floor and unit management

### 👥 User Management
- User registration and profile management
- Role-based user management
- Contact information and address management

### 🏊 Amenity Booking System
- Amenity availability checking
- Time slot management
- Booking creation and management
- Booking history and status tracking

### 💰 Billing & Payment System
- Rent and maintenance bill generation
- Utility bill management
- Payment tracking and processing
- Financial reports and analytics

### 🔧 Maintenance Ticket System
- Maintenance request creation
- Ticket assignment and tracking
- Priority management
- Resolution tracking

### 📢 Notice Board
- Notice creation and publishing
- Category and priority management
- Expiry date handling
- Read receipts

### 👤 Visitor Management
- Visitor registration and approval
- Check-in/check-out system
- Host notification
- Visitor logs and history

### 📊 Dashboard & Reporting
- Real-time statistics
- Financial reports
- Maintenance reports
- Occupancy reports

## Technology Stack

- **Java 8**
- **Spring Boot 2.6.2**
- **Spring Security** with JWT
- **Spring Data JPA**
- **MySQL 8.0**
- **Maven**
- **Lombok**
- **JUnit 5** for testing
- **H2 Database** for testing

## API Endpoints

### Authentication
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup` - User registration

### Dashboard
- `GET /api/dashboard/stats` - Get dashboard statistics
- `GET /api/dashboard/bookings/today` - Today's amenity bookings
- `GET /api/dashboard/payments/pending` - Pending rent payments
- `GET /api/dashboard/tickets/open` - Open maintenance tickets
- `GET /api/dashboard/bills/utility/due` - Due utility bills

### User Management
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/role/{role}` - Get users by role
- `POST /api/users` - Create user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Apartment Management
- `GET /api/apartments` - Get all apartments
- `GET /api/apartments/{id}` - Get apartment by ID
- `GET /api/apartments/tower/{towerId}` - Get apartments by tower
- `GET /api/apartments/status/{status}` - Get apartments by status
- `POST /api/apartments` - Create apartment
- `PUT /api/apartments/{id}` - Update apartment
- `DELETE /api/apartments/{id}` - Delete apartment

### Tower Management
- `GET /api/towers` - Get all towers
- `GET /api/towers/{id}` - Get tower by ID
- `POST /api/towers` - Create tower
- `PUT /api/towers/{id}` - Update tower
- `DELETE /api/towers/{id}` - Delete tower

### Amenity Management
- `GET /api/amenities` - Get all amenities
- `GET /api/amenities/{id}` - Get amenity by ID
- `GET /api/amenities/type/{type}` - Get amenities by type
- `POST /api/amenities` - Create amenity
- `PUT /api/amenities/{id}` - Update amenity
- `DELETE /api/amenities/{id}` - Delete amenity

### Booking Management
- `GET /api/bookings` - Get all bookings
- `GET /api/bookings/{id}` - Get booking by ID
- `GET /api/bookings/user/{userId}` - Get bookings by user
- `GET /api/bookings/amenity/{amenityId}` - Get bookings by amenity
- `POST /api/bookings` - Create booking
- `PUT /api/bookings/{id}` - Update booking
- `DELETE /api/bookings/{id}` - Delete booking

### Billing Management
- `GET /api/bills` - Get all bills
- `GET /api/bills/{id}` - Get bill by ID
- `GET /api/bills/apartment/{apartmentId}` - Get bills by apartment
- `GET /api/bills/status/{status}` - Get bills by status
- `POST /api/bills` - Create bill
- `PUT /api/bills/{id}` - Update bill
- `DELETE /api/bills/{id}` - Delete bill

### Payment Management
- `GET /api/payments` - Get all payments
- `GET /api/payments/{id}` - Get payment by ID
- `GET /api/payments/bill/{billId}` - Get payments by bill
- `POST /api/payments` - Create payment
- `PUT /api/payments/{id}` - Update payment
- `DELETE /api/payments/{id}` - Delete payment

### Ticket Management
- `GET /api/tickets` - Get all tickets
- `GET /api/tickets/{id}` - Get ticket by ID
- `GET /api/tickets/apartment/{apartmentId}` - Get tickets by apartment
- `GET /api/tickets/user/{userId}` - Get tickets by user
- `POST /api/tickets` - Create ticket
- `PUT /api/tickets/{id}` - Update ticket
- `DELETE /api/tickets/{id}` - Delete ticket

### Notice Management
- `GET /api/notices` - Get all notices
- `GET /api/notices/published` - Get published notices
- `GET /api/notices/active` - Get active notices
- `GET /api/notices/{id}` - Get notice by ID
- `POST /api/notices` - Create notice
- `PUT /api/notices/{id}` - Update notice
- `DELETE /api/notices/{id}` - Delete notice

### Visitor Management
- `GET /api/visitors` - Get all visitors
- `GET /api/visitors/{id}` - Get visitor by ID
- `GET /api/visitors/user/{userId}` - Get visitors by user
- `GET /api/visitors/status/{status}` - Get visitors by status
- `POST /api/visitors` - Create visitor
- `PUT /api/visitors/{id}` - Update visitor
- `DELETE /api/visitors/{id}` - Delete visitor

## Database Schema

The application uses the following main entities:

- **User** - System users (Admin, Manager, Resident)
- **Tower** - Building towers
- **Apartment** - Individual apartments
- **Amenity** - Society amenities (Pool, Gym, etc.)
- **Booking** - Amenity bookings
- **Bill** - Rent, maintenance, and utility bills
- **Payment** - Payment records
- **Ticket** - Maintenance tickets
- **Notice** - Society notices
- **Visitor** - Visitor records

## Setup and Installation

### Prerequisites
- Java 8 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd society-management-system-bed
   ```

2. **Configure Database**
   - Create a MySQL database named `society_management`
   - Update database credentials in `src/main/resources/application.properties`

3. **Build the application**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   The application will start on `http://localhost:8080`

### Configuration

Update the following properties in `application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/society_management
spring.datasource.username=your_username
spring.datasource.password=your_password

# JWT Configuration
jwt.secret=your_jwt_secret
jwt.expiration=86400000

# CORS Configuration
cors.allowed.origins=http://localhost:3000
```

## Testing

### Run Tests
```bash
mvn test
```

### Test Coverage
The project includes comprehensive unit tests and integration tests covering:
- Controller layer tests
- Service layer tests
- Repository layer tests
- Security tests

## API Documentation

The API follows RESTful conventions and returns JSON responses in the following format:

### Success Response
```json
{
  "success": true,
  "data": { ... },
  "message": "Operation completed successfully"
}
```

### Error Response
```json
{
  "success": false,
  "error": "Error message"
}
```

## Security

- JWT-based authentication
- Password encryption using BCrypt
- CORS configuration for frontend integration
- Role-based access control
- Input validation and sanitization

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## License

This project is licensed under the MIT License.

## Support

For support and questions, please contact the development team or create an issue in the repository.