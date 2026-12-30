# Ticket Booking System

Semester project for **Software Testing (2010031410)**.
Milestone 1 covers Test-Driven Development, dependency injection and mocking.
Milestone 2 adds discounts, input space modeling and pair-wise testing.

## Team

- Hadeel Nabeel Saadeddin Jarrar (ID 2431380, GitHub: `hadeeljr`)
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
mvn clean test
```

All tests should pass and Maven should print `BUILD SUCCESS`.

## Project structure

- `src/main/java/edu/course/booking/`
  - `BookingManager`: processes a booking request.
  - `BookingRequest`: customer ID, event ID, number of tickets, price per ticket,
    customer type, orders in the last year, newsletter subscription.
  - `CustomerType`: `NEW`, `REGULAR`, `PREMIUM`.
  - `DiscountCalculator`: returns the discount percentage (maximum 15%).
  - `IPaymentGateway`, `INotificationService`, `IEventRepository`:
    interfaces injected into `BookingManager` through its constructor.
- `src/test/java/edu/course/booking/`
  - `BookingManagerTest`: JUnit 5 tests that replace the three dependencies
    with Mockito mocks.
  - `DiscountCalculatorTest`: discount rules, boundaries, invalid inputs and
    the pair-wise set.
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

## Discount rules (Milestone 2)

Base 5%, newsletter +2%, `REGULAR` +3%, `PREMIUM` +5%, 10 or more orders +5%,
capped at 15%. A null customer type, negative orders, or `NEW` with 10 or more
orders throws `IllegalArgumentException`.

## Report

The Milestone 1 report is in `docs/report.pdf`.
