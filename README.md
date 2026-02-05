# Spring Security Demo Project

This is a complete Spring Boot application demonstrating Spring Security integration with user authentication, role-based access control, and email notifications.

## Features

- User Registration and Login
- Role-based Access Control (USER, ADMIN, SUPERADMIN)
- Password Encryption with BCrypt
- Email Notifications for Account Activation/Deactivation
- User Account Management
- Role Management
- MySQL Database Integration

## Prerequisites

- Java 11 or higher
- Maven 3.6+
- MySQL 8.0+
- An email account for SMTP (Gmail recommended)

## Database Setup

1. Create a MySQL database:
```sql
CREATE DATABASE amsdb2;
```

2. The application will automatically create the required tables on startup.

3. Add initial roles manually or through the application:
   - Navigate to http://localhost:8088/role/add
   - Add roles: USER, ADMIN, SUPERADMIN

## Configuration

1. Update `src/main/resources/application.properties`:

### Database Configuration
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/amsdb2?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### Email Configuration (Gmail)
```properties
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

**Note:** For Gmail, you need to:
- Enable 2-factor authentication
- Generate an App Password (https://myaccount.google.com/apppasswords)
- Use the App Password in the configuration

## Running the Application

1. Build the project:
```bash
mvn clean install
```

2. Run the application:
```bash
mvn spring-boot:run
```

3. Access the application at: http://localhost:8088

## Initial Setup Steps

1. **Add Roles:**
   - Go to http://localhost:8088/role/add
   - Add "USER" role
   - Add "ADMIN" role
   - Add "SUPERADMIN" role (optional)

2. **Register a User:**
   - Go to http://localhost:8088/registration
   - Fill in the registration form
   - User will be created with "USER" role and inactive status

3. **Activate User:**
   - Login with admin credentials (you'll need to activate at least one admin user manually in the database first)
   - Go to http://localhost:8088/accounts/list
   - Activate the user account
   - User will receive an email notification

## Project Structure

```
spring-security-demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── configuration/
│   │   │   │   ├── SecurityConfiguration.java
│   │   │   │   └── WebMvcConfig.java
│   │   │   ├── controllers/
│   │   │   │   ├── AccountController.java
│   │   │   │   ├── LoginController.java
│   │   │   │   └── RoleController.java
│   │   │   ├── entities/
│   │   │   │   ├── Role.java
│   │   │   │   └── User.java
│   │   │   ├── repositories/
│   │   │   │   ├── RoleRepository.java
│   │   │   │   └── UserRepository.java
│   │   │   ├── service/
│   │   │   │   └── UserService.java
│   │   │   └── SpringSecurityDemoApplication.java
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── error/
│   │       │   │   └── 403.html
│   │       │   ├── fragments/
│   │       │   │   ├── footer.html
│   │       │   │   └── header.html
│   │       │   ├── role/
│   │       │   │   ├── addRole.html
│   │       │   │   └── listRoles.html
│   │       │   ├── user/
│   │       │   │   └── listUsers.html
│   │       │   ├── home.html
│   │       │   ├── login.html
│   │       │   └── registration.html
│   │       └── application.properties
│   └── test/
└── pom.xml
```

## Access Control

- **Public Access:**
  - `/login`
  - `/registration`
  - `/role/**`
  - `/accounts/**`

- **USER Role:**
  - Can access `/article/**` (placeholder - implement your article controller)

- **ADMIN Role:**
  - Can access `/provider/**` (placeholder - implement your provider controller)

- **SUPERADMIN Role:**
  - Can access both `/article/**` and `/provider/**`

## Key Endpoints

- `GET /` or `GET /login` - Login page
- `GET /registration` - User registration
- `POST /registration` - Register new user
- `GET /home` - Home dashboard (requires authentication)
- `GET /role/list` - List all roles
- `GET /role/add` - Add new role
- `GET /accounts/list` - List all user accounts
- `GET /accounts/enable/{id}/{email}` - Activate user account
- `GET /accounts/disable/{id}/{email}` - Deactivate user account
- `POST /accounts/updateRole` - Update user role
- `GET /logout` - Logout

## Security Features

1. **Password Encryption:** BCrypt with salt
2. **CSRF Protection:** Disabled for simplicity (enable in production)
3. **Session Management:** Form-based authentication
4. **Role-Based Access:** Method-level security with `@PreAuthorize`
5. **Access Denied Handling:** Custom 403 error page

## Email Notifications

Users receive email notifications when:
- Account is activated
- Account is deactivated

Customize email templates in `AccountController.sendEmail()` method.

## Troubleshooting

1. **Database Connection Issues:**
   - Verify MySQL is running
   - Check database credentials in application.properties
   - Ensure database `amsdb2` exists

2. **Email Not Sending:**
   - Verify SMTP settings
   - For Gmail: Use App Password, not regular password
   - Check firewall settings for port 587

3. **Login Failures:**
   - Ensure user account is activated (active = 1)
   - Verify password meets minimum requirements (5 characters)
   - Check that USER role exists in database

## Next Steps

To complete the application, you can:
1. Implement Article and Provider controllers
2. Add more validation rules
3. Enhance email templates
4. Add password reset functionality
5. Implement remember-me functionality
6. Add user profile management
7. Enable CSRF protection for production

## License

This project is for educational purposes.

## Author

Spring Security Workshop Tutorial
