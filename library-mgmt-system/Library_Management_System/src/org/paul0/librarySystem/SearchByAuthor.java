package org.paul0.librarySystem;

import java.util.List;
import java.util.stream.Collectors;


public class SearchByAuthor implements SearchStrategy {
    @Override
    public List<BookEntity> search(List<BookEntity> books, String query) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(query))
                .collect(Collectors.toList());
    }
}

