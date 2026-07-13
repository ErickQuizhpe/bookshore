package org.cat.bookstop.domain.service;

import org.cat.bookstop.domain.model.Book;

import java.util.List;

public class BookService {

    public static List<Book> filterByAuthorNameAndYear(List<Book> books, String authorName, Integer year) {
        return books.stream()
                .filter(book -> fullAuthorName(book).equalsIgnoreCase(authorName))
                .filter(book -> book.getPublicationYear().equals(year))
                .toList();
    }

    private static String fullAuthorName(Book book) {
        return book.getAuthor().getFirstName() + " " + book.getAuthor().getLastName();
    }
}
