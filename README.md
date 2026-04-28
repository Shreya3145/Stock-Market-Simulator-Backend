# Stock Market Simulator Backend

A backend system simulating stock trading operations with authentication, portfolio management, and transaction handling.

## Tech Stack
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- MySQL
- Flutter (frontend - WIP)
- Postman (API testing)

## Features
- User authentication using JWT and BCrypt password hashing
- Portfolio management with balance tracking and updates
- Buy/sell stock operations with validation
- Relational data modeling (User, Stock, Portfolio, Transaction)
- REST APIs for trading and account management

## API

### Auth
- `POST /auth/register` - Register a new user
- `POST /auth/login` - Authenticate user and return JWT

### Stocks
- `GET /stocks` - Fetch available stocks

### Trading
- `POST /trade/buy` - Buy stocks
- `POST /trade/sell` - Sell stocks

### Portfolio
- `GET /portfolio` - View user portfolio