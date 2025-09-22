package org.paul0.librarySystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationService {
    private final Map<BookEntity, List<PatronEntity>> reservations = new HashMap<>();

    public void addReservation(BookEntity book, PatronEntity patron) {
        reservations.computeIfAbsent(book, k -> new ArrayList<>()).add(patron);
    }

    public void notifyPatrons(BookEntity book, NotificationService notificationService) {
        if (reservations.containsKey(book)) {
            for (PatronEntity patron : reservations.get(book)) {
                notificationService.notify("Book available: " + book.getTitle(), patron);
            }
            reservations.remove(book);
        }
    }
}
