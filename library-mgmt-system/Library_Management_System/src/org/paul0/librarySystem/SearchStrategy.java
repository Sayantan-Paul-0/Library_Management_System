package org.paul0.librarySystem;

import java.util.List;

public interface SearchStrategy {
    List<BookEntity> search(List<BookEntity> books, String query);
}
