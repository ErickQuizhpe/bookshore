package org.cat.bookstop.application.ports.input;

import org.cat.bookstop.domain.model.Book;

import java.util.List;
import java.util.UUID;

public interface IBookUseCase {
    Book create(Book book);
    List<Book> findByAuthorNameAndYear(String authorName, Integer year);
}
