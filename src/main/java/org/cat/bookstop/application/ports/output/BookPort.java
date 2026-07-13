package org.cat.bookstop.application.ports.output;

import org.cat.bookstop.domain.model.Book;

import java.util.List;

public interface BookPort {
    Book create(Book book);
    List<Book> findAll();
}
