package org.paul0.librarySystem;

import java.util.ArrayList;
import java.util.List;

public class PatronEntity {

    private final String name;
    private final String id;
    private final List<BookEntity> borrowedBooks = new ArrayList<>();

    public PatronEntity(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public List<BookEntity> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(BookEntity book) {
        borrowedBooks.add(book);
    }

    public void returnBook(BookEntity book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        return "Patron: " + name + " (ID: " + id + ")";
    }

}