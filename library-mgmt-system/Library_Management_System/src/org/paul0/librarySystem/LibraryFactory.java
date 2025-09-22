package org.paul0.librarySystem;

public class LibraryFactory {
    public static BookEntity createBook(String title, String author, String isbn, int year) {
        return new BookEntity(title, author, isbn, year);
    }

    public static PatronEntity createPatron(String name, String id) {
        return new PatronEntity(name, id);
    }
}
