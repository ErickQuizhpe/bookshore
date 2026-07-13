package org.cat.bookstop.application.usecase;

import org.cat.bookstop.application.ports.input.IBookUseCase;
import org.cat.bookstop.application.ports.output.BookPort;
import org.cat.bookstop.domain.model.Book;
import org.cat.bookstop.domain.service.BookService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookUseCase implements IBookUseCase {

    private final BookPort bookPort;

    public BookUseCase(BookPort bookPort) {
        this.bookPort = bookPort;
    }

    @Override
    public Book create(Book book){
        return bookPort.create(book);
    }

    @Override
    public List<Book> findByAuthorNameAndYear(String authorName, Integer year){
        List<Book> books = bookPort.findAll();
        return BookService.filterByAuthorNameAndYear(books, authorName, year);
    }
}
