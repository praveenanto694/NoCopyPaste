# NoCopyPaste

A hands-on Java backend development learning project, built from scratch to strengthen programming fundamentals and develop independent problem-solving skills.

## Learning objectives

- Understand concepts before implementing them.
- Write code independently rather than copying existing solutions.
- Translate business requirements into working Java code.
- Gradually evolve a console application into a backend application.

## Technology stack

- Java 21
- IntelliJ IDEA
- IntelliJ build system (Maven not introduced yet)
- Git and GitHub for version control

## Current application

A console-based order management application that validates orders, calculates monetary totals, stores unique orders in memory and supports searching by order ID.

```text
NoCopyPaste/
├── src/
│   └── com/nocopypaste/
│       ├── Order.java
│       ├── OrderService.java
│       └── Main.java
├── .gitignore
└── README.md
```

The `Order` class contains order data, constructor validation and total calculation. `OrderService` manages in-memory storage and business operations, returning data or propagating exceptions. `Main` creates and reuses the service, handles exceptions and displays results. The `out/` directory is generated during compilation and should not be committed.

## Learning journal

### Day 1 — 28 November 2026

**Focus:** Core Java, object-oriented programming, exception handling and collections.

**Status:** Exercises 1.1–1.9 completed.

| Exercise | Implementation | Concepts to revise |
| --- | --- | --- |
| 1.1 | Created the `Order` class with fields, constructor and getters. | Classes, objects, encapsulation, `this`, `private`, `final` |
| 1.2 | Created multiple order objects and accessed their data. | Object creation, references, constructors, `BigDecimal` |
| 1.3 | Implemented `calculateTotalAmount()`. | Business logic, return values, derived data, monetary calculations |
| 1.4 | Added constructor validation for all order attributes. | Guard clauses, fail-fast, null checks, `isBlank()`, `signum()`, short-circuit evaluation |
| 1.5 | Tested invalid orders without exception handling. | Exception propagation, stack traces, execution flow |
| 1.6 | Handled invalid orders using `try-catch`. | Specific exception types, `getMessage()`, continuing execution |
| 1.7 | Refactored repeated processing into `processOrder()`. | DRY, method parameters, variable scope, `static`, refactoring |
| 1.8 | Stored valid orders in an `ArrayList` and calculated a summary. | Collections, generics, enhanced for loop, `BigDecimal` immutability |
| 1.9 | Replaced the list with a `HashMap`, prevented duplicate IDs and implemented order search. | Key-value storage, `containsKey()`, `put()`, `get()`, `entrySet()`, duplicate prevention |

### Day 1 — Quick revision notes

- **Class vs object:** A class defines structure and behaviour; an object is an instance of that class.
- **Encapsulation:** Keep fields private and expose controlled access through methods.
- **`final`:** Prevents reassignment of a variable; a final collection reference does not make the collection immutable.
- **`static`:** A member belongs to the class rather than an individual instance.
- **`BigDecimal`:** Use decimal strings for monetary inputs. Operations such as `add()` and `multiply()` return new values.
- **Short-circuit evaluation:** `&&` stops at the first false operand; `||` stops at the first true operand. Check for null before calling methods on a reference.
- **Guard clauses:** Reject invalid input early, without unnecessary nested conditions.
- **Stack traces:** `<init>` refers to a constructor; `<clinit>` refers to class initialization. Use class names and line numbers to locate errors.
- **Exception handling:** Catch specific exceptions. One catch block is sufficient when multiple operations throw the same exception and require the same handling.
- **ArrayList:** Resizable collection that allows duplicates.
- **HashMap:** Stores unique keys, supports average O(1) key lookup and does not guarantee iteration order. `put()` replaces the value for an existing key.
- **Refactoring:** Improve internal code structure without changing intended behaviour.

### Day 1 — Business rules

- Order ID, customer name and product name must not be null or blank.
- Quantity and price must be greater than zero; price must not be null.
- Duplicate order IDs must be rejected without overwriting existing orders.
- Only successful orders are stored and included in the summary.
- Searching for an unknown order ID must be handled gracefully.

### Day 1 — Test scenarios

| Order ID | Customer | Product | Quantity | Unit price | Expected result |
| --- | --- | --- | ---: | ---: | --- |
| ORD001 | John | Laptop | 2 | 45000.50 | Accepted |
| ORD002 | David | Keyboard | -3 | 1500.75 | Rejected: invalid quantity |
| ORD003 | Peter | Mouse | 5 | 41000.00 | Accepted |
| ORD001 | James | Monitor | 2 | 25000.00 | Rejected: duplicate ID |

Expected summary and search results:

```text
--- Order Summary ---
ORD001 : 90001.00
ORD003 : 205000.00
Successful orders : 2
Combined total : 295001.00
--- Search Results ---
Searching for ORD003
Customer: Peter
Product: Mouse
Quantity: 5
Total amount: 205000.00
Searching for ORD005
Order not found
```

The order of summary entries may differ because `HashMap` does not guarantee iteration order. These scenarios were verified through console execution, not automated unit tests.

### Day 1 — Code review improvements

- Rename `ordersList` to `ordersMap` to reflect the collection type.
- Simplify nested `try-catch` blocks into one when both failures require identical handling.
- Use meaningful variable names and clear validation messages.

The latest shared source confirms the Map rename and simplified exception handling.

### Day 2 — 29 November 2026

**Focus:** Separation of responsibilities and variable scope.

**Status:** Exercise 2.1 completed.

- Introduced `OrderService` and moved storage, order processing, searching and summary operations out of `Main`.
- Used a private, final, non-static Map and public instance methods.
- Kept `Order` unchanged and made `Main` coordinate the service calls.
- Identified an accumulation bug: declaring `combinedValue` as an instance field caused repeated summary calls to produce 295001.00, 590002.00 and 885003.00 (predicted values).
- Fixed the bug by declaring the accumulator locally inside the summary method. Repeated calls were verified on Day 3.

**Revision:** Single Responsibility Principle (SRP), encapsulation, instance state, static vs instance members, narrowest necessary variable scope.

### Day 3 — 30 November 2026

**Focus:** Reusable service-layer design.

**Status:** Exercise 2.2, Parts A–C completed.

| Part | Implementation | Concepts to revise |
| --- | --- | --- |
| A | Changed `searchOrder()` to return an `Order` or `null`; moved display logic into a private helper in `Main`. | Return types, null handling, separation of presentation and business logic |
| B | Changed `processOrder()` to return the created order; moved exception handling to the caller and passed the existing service into the helper method. | Exception propagation, object identity, instance state, explicit dependency passing |
| C | Replaced service-side summary printing with `getAllOrders()`, `getOrderCount()` and `getCombinedTotal()`. | Collection conversion, defensive copying, reusable methods |

#### Debugging lesson — Reuse the same service instance

Creating `new OrderService()` inside the processing helper created a separate Map for each invocation. Duplicate IDs were accepted and the service used for summary and search remained empty. The fix was to create one service in `main()` and pass it into the helper. This introduces the idea of supplying a dependency rather than constructing it inside the consumer.

#### Current service contract

| Method | Return type | Behaviour |
| --- | --- | --- |
| `processOrder(...)` | `Order` | Validates, rejects duplicate IDs, stores and returns the order; throws `IllegalArgumentException` on validation or duplicate failure. |
| `searchOrder(String orderId)` | `Order` | Returns the matching order or `null`. |
| `getAllOrders()` | `List<Order>` | Returns a new `ArrayList` containing stored orders. |
| `getOrderCount()` | `int` | Returns the number of stored orders. |
| `getCombinedTotal()` | `BigDecimal` | Calculates the combined total using a local accumulator. |

#### Quick revision notes — Days 2 and 3

- `private` controls access, `static` controls class vs instance ownership, and `final` prevents reassignment.
- Each service instance owns its own non-static Map. Reusing a reference is different from creating a new object.
- Keep temporary calculations local; retain instance fields only when state must persist.
- Services return data or throw exceptions; callers decide how to display or handle outcomes.
- Catch each failed order independently so later orders can still be processed.
- `ordersMap.values()` returns a collection view. `new ArrayList<>(ordersMap.values())` creates a shallow defensive copy: list changes do not change the Map, but the Order references are shared.
- Use `values()` instead of `entrySet()` when keys are not needed. This is a suggested cleanup, not yet confirmed in the source.
- The diamond operator (`<>`) lets Java infer generic types.

#### Latest verified console output

```text
Order ORD001 successfully processed
The order number : ORD002 failed because : Quantity should not be zero or less
Order ORD003 successfully processed
The order number : ORD001 failed because : Order ID Already exists
--- Order Summary ---
ORD003 : 205000.00
ORD001 : 90001.00
Successful orders : 2
Combined total : 295001.00
Search Result for Order : ORD003
Customer : Peter
Product : Mouse
Quantity : 5
Total Amount : 205000.00
Order ORD005 not found

Process finished with exit code 0
```

Verified using the shared console output; automated tests have not yet been introduced. Summary iteration order is not guaranteed.

### Next exercises — Pending

- Exercise 2.3: Interfaces and abstraction
- Polymorphism and dependency injection fundamentals
- Streams, lambda expressions and Optional
- Maven project conversion and JUnit testing

## How to run

1. Clone the repository and open it in IntelliJ IDEA.
2. Configure Java 21 as the project SDK and mark `src` as a source root if necessary.
3. Open `Main.java` and run its `main()` method.

## Future learning roadmap

- [ ] Core Java and application design
- [ ] Maven and Spring Boot
- [ ] REST APIs and dependency injection
- [ ] SQL, JPA, Hibernate and DTOs
- [ ] Microservices and logging
- [ ] ActiveMQ and Kafka
- [ ] OpenShift, Argo CD and Grafana
- [ ] End-to-end integration and revision

## Project scope

This is an independent educational project using sample data. It does not contain company source code, credentials or proprietary configurations. It is not intended to be a production-ready application.
