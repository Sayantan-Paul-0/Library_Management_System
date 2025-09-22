package org.paul0.librarySystem;

import java.util.List;
import java.util.stream.Collectors;

public class SearchByTitle implements SearchStrategy {
    @Override
    public List<BookEntity> search(List<BookEntity> books, String query) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(query))
                .collect(Collectors.toList());
    }
}
