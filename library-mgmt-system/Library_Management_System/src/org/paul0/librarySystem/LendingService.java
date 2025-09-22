package org.paul0.librarySystem;

public class LendingService {
    private final ReservationService reservationService;
    private final NotificationService notificationService;

    public LendingService(ReservationService reservationService, NotificationService notificationService) {
        this.reservationService = reservationService;
        this.notificationService = notificationService;
    }

    public void checkoutBook(BookEntity book, PatronEntity patron) {
        if (!book.isBorrowed()) {
            book.borrowBook();
            patron.borrowBook(book);
            System.out.println(patron.getName() + " borrowed " + book.getTitle());
        } else {
            System.out.println(book.getTitle() + " is already borrowed. Adding reservation.");
            reservationService.addReservation(book, patron);
        }
    }

    public void returnBook(BookEntity book, PatronEntity patron) {
        if (book.isBorrowed()) {
            book.returnBook();
            patron.returnBook(book);
            System.out.println(patron.getName() + " returned " + book.getTitle());
            reservationService.notifyPatrons(book, notificationService);
        }
    }
}