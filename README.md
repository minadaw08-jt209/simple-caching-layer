# Simple In-Memory Caching Layer

## Overview

This project implements a simple in-memory caching mechanism to improve application performance by reducing repeated database calls.

The caching layer is implemented using the Singleton design pattern and follows layered architecture principles.

---

## Objective

The goal of this project is to enhance performance by caching frequently requested data and preventing unnecessary database access.

---

## Architecture

The project follows a layered architecture:

Controller (Main)
↓
Service (Business Logic + Cache Management)
↓
Repository (Data Access Layer)
↓
Data Storage (In-Memory Database)

The caching mechanism is implemented in the Service layer and does not break the layered architecture.

---

## Program Output
![Program Output](docs/screenshots/output.png)

## Project Structure
![Project Structure](docs/screenshots/structure.png)


---

## Caching Implementation

- The cache is stored in memory using `ConcurrentHashMap`.
- The `InMemoryCache` class is implemented as a Singleton.
- Only one cache instance exists in the application.
- The `getAllBooks()` method result is cached.
- Repeated calls return data from cache instead of querying the repository.

---

## Cache Invalidation

The cache is automatically invalidated after:

- addBook()
- updateBook()
- deleteBook()

A manual cache clearing method is also provided:

`clearCache()`


---

## SOLID Principles

- **Single Responsibility Principle**  
  Cache handles storage, Service handles business logic, Repository handles data access.

- **Dependency Inversion Principle**  
  Service depends on the `Cache` interface rather than a concrete implementation.

---

## Technologies Used

- Java
- OOP Principles
- Singleton Pattern
- Layered Architecture

---

## How to Run

1. Run the `Main` class.
2. Observe console output:
    - First call to `getAllBooks()` queries the repository.
    - Second call retrieves data from cache.
    - After update/delete, cache is invalidated.

---

## Conclusion

This project demonstrates how to implement a simple, efficient, and clean caching layer without breaking architectural principles. The solution improves performance while maintaining code readability and modularity.
