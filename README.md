# Ticket Booking System - Milestone 1

Semester project for **Software Testing (2010031410)**.
Milestone 1 focuses on Test-Driven Development, testable design with
dependency injection, and mocking.

## Team

- Hadeel Nabil Saadeddin Jarrar (ID 2431380, GitHub: `hadeeljr`)
- Shahrazad Fayez Khanfar (ID 2431643, GitHub: `shahrazad-77`)

## Technologies

- Java
- Maven
- JUnit 5
- Mockito

## How to build and run the tests

Make sure a JDK and Maven are installed, then run this command from the
project root (the folder that contains `pom.xml`):

```bash
mvn test
```

All tests should pass and Maven should print `BUILD SUCCESS`.

## Project structure

- `src/main/java/edu/course/booking/`
  - `BookingManager`: processes a booking request.
  - `BookingRequest`: customer ID, event ID, number of tickets, price per ticket.
  - `IPaymentGateway`, `INotificationService`, `IEventRepository`:
    interfaces injected into `BookingManager` through its constructor.
- `src/test/java/edu/course/booking/`
  - `BookingManagerTest`: JUnit 5 tests that replace the three dependencies
    with Mockito mocks.
- `src/main/java/edu/course/example/` and `src/test/java/edu/course/example/`:
  the example provided with the starter project (not part of the assessed system).

## Implemented behaviors

- **M1-US1 Successful booking:** the event is checked, the payment is
  processed with the calculated total, the booking is saved, a confirmation
  is sent, and the transaction ID is returned.
- **M1-US2 Invalid request:** an invalid request throws
  `IllegalArgumentException` before any dependency is used.
- **M1-US3 Sold-out event:** a sold-out event throws `IllegalStateException`;
  no payment, saving, or confirmation happens.
- **M1-US4 Failed payment:** an exception thrown by the payment gateway
  propagates; nothing is saved and no confirmation is sent.

## Report

The Milestone 1 report is in `docs/report.pdf`.