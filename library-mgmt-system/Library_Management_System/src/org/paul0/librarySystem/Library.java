package org.paul0.librarySystem;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<BookEntity> books = new ArrayList<>();
    private final List<PatronEntity> patrons = new ArrayList<>();

    public void addBook(BookEntity book) {
        books.add(book);
    }

    public void removeBook(BookEntity book) {
        books.remove(book);
    }

    public List<BookEntity> getBooks() {
        return books;
    }

    public void addPatron(PatronEntity patron) {
        patrons.add(patron);
    }

    public List<PatronEntity> getPatrons() {
        return patrons;
    }
}