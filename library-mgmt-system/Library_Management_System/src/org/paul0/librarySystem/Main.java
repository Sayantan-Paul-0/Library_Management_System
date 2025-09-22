package org.paul0.librarySystem;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        ReservationService reservationService = new ReservationService();
        NotificationService notificationService = new EmailNotificationService();
        LendingService lendingService = new LendingService(reservationService, notificationService);

        BookEntity book1 = LibraryFactory.createBook("1984", "George Orwell", "123", 1949);
        BookEntity book2 = LibraryFactory.createBook("Norwegian Wood", "Haruki Murakami", "456", 1987);
        PatronEntity patron1 = LibraryFactory.createPatron("Sayantan", "P1");
        PatronEntity patron2 = LibraryFactory.createPatron("Shahir", "P2");

        library.addBook(book1);
        library.addBook(book2);
        library.addPatron(patron1);
        library.addPatron(patron2);


        lendingService.checkoutBook(book1, patron1);
        lendingService.checkoutBook(book1, patron2);
        lendingService.returnBook(book1, patron1);

        SearchStrategy searchByAuthor = new SearchByAuthor();
        List<BookEntity> results = searchByAuthor.search(library.getBooks(), "George Orwell");
        System.out.println("Search results: " + results);
    }
}
