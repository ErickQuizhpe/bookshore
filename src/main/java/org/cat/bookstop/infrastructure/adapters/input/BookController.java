package org.cat.bookstop.infrastructure.adapters.input;

import org.cat.bookstop.application.ports.input.IAuthorUseCase;
import org.cat.bookstop.application.ports.input.IBookUseCase;
import org.cat.bookstop.domain.model.Author;
import org.cat.bookstop.domain.model.Book;
import org.cat.bookstop.infrastructure.adapters.input.dto.BookRequest;
import org.cat.bookstop.infrastructure.adapters.input.dto.BookResponse;
import org.cat.bookstop.infrastructure.adapters.input.mapper.BookRequestMapper;
import org.cat.bookstop.infrastructure.adapters.input.mapper.BookResponseMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/books")
public class BookController {

    private final IBookUseCase bookUseCase;
    private final IAuthorUseCase authorUseCase;

    public BookController(IBookUseCase bookUseCase, IAuthorUseCase authorUseCase) {
        this.bookUseCase = bookUseCase;
        this.authorUseCase = authorUseCase;
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody BookRequest request) {
        Author author = authorUseCase.findById(request.getAuthorId());
        Book book = BookRequestMapper.INSTANCE.toBook(request);
        book.setAuthor(author);

        Book created = bookUseCase.create(book);
        return new ResponseEntity<>(
                BookResponseMapper.INSTANCE.toBookResponse(created),
                    HttpStatus.CREATED
                );
    }
}
