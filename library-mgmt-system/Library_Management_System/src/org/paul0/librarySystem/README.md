# Library Management System (Java)

This is an example **Library Management System** built in Java.  
It demonstrates **OOP principles**, **SOLID**, and two design patterns (**Factory** + **Observer**).

---

## Features

- Manage **Books** and **Patrons**
- Add, remove, and search books
- Checkout and return books
- Track borrowed books per patron
- **Reservations** with notifications when books become available
- **Search strategies** (title, author, ISBN)
- Simple **Factory Pattern** for object creation
- Simple **Observer Pattern** for reservations/notifications

---

## SOLID Principles

- **SRP** → Book = book data, Patron = patron data, Library = storage, LendingService = lending
- **OCP** → New search strategies can be added without changing core logic
- **LSP** → Future subclasses of `BookEntity` or `PatronEntity` will work without breaking code
- **ISP** → Interfaces like `SearchStrategy`, `NotificationService` are small and specific
- **DIP** → `LendingService` depends on `NotificationService` abstraction, not implementation

---

## Design Patterns

- **Factory Pattern** : `LibraryFactory` creates `BookEntity` and `PatronEntity` objects
- **Observer Pattern** : `ReservationService` + `NotificationService` handle reservations and notifications

---

## Class Diagram

```mermaid
classDiagram
class Book {
- String title
- String author
- String isbn
- int publicationYear
- boolean isBorrowed
}

    class Patron {
        - String name
        - String id
        - List~Book~ borrowedBooks
    }

    class Library {
        - List~Book~ books
        - List~Patron~ patrons
        + addBook(Book)
        + removeBook(Book)
        + addPatron(Patron)
    }

    class LendingService {
        + checkoutBook(Book, Patron)
        + returnBook(Book, Patron)
    }

    class ReservationService {
        - Map~Book,List~Patron~~ reservations
        + addReservation(Book, Patron)
        + notifyPatrons(Book, NotificationService)
    }

    class NotificationService {
        <<interface>>
        + notify(Patron, String)
    }

    class EmailNotificationService {
        + notify(Patron, String)
    }

    class SearchStrategy {
        <<interface>>
        + search(List~Book~, String): List~Book~
    }

    class SearchByTitle
    class SearchByAuthor
    class SearchByISBN

    class LibraryFactory {
        + createBook(String, String, String, int)
        + createPatron(String, String)
    }

    %% Relationships
    Book "1" <-- "many" Patron : borrows
    Library "1" o-- "many" Book
    Library "1" o-- "many" Patron
    LendingService --> Book
    LendingService --> Patron
    LendingService --> NotificationService
    ReservationService --> Book
    ReservationService --> Patron
    ReservationService --> NotificationService

    NotificationService <|.. EmailNotificationService
    SearchStrategy <|.. SearchByTitle
    SearchStrategy <|.. SearchByAuthor
    SearchStrategy <|.. SearchByISBN
```