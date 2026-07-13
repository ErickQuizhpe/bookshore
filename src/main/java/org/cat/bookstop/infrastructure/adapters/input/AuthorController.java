package org.cat.bookstop.infrastructure.adapters.input;

import org.cat.bookstop.application.ports.input.IAuthorUseCase;
import org.cat.bookstop.application.ports.input.IBookUseCase;
import org.cat.bookstop.domain.model.Author;
import org.cat.bookstop.domain.model.Book;
import org.cat.bookstop.infrastructure.adapters.input.dto.AuthorRequest;
import org.cat.bookstop.infrastructure.adapters.input.dto.AuthorResponse;
import org.cat.bookstop.infrastructure.adapters.input.dto.BookResponse;
import org.cat.bookstop.infrastructure.adapters.input.mapper.AuthorRequestMapper;
import org.cat.bookstop.infrastructure.adapters.input.mapper.AuthorResponseMapper;
import org.cat.bookstop.infrastructure.adapters.input.mapper.BookResponseMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/authors")
public class AuthorController {

    private final IAuthorUseCase authorUseCase;
    private final IBookUseCase bookUseCase;

    public AuthorController(IAuthorUseCase authorUseCase, IBookUseCase bookUseCase) {
        this.authorUseCase = authorUseCase;
        this.bookUseCase = bookUseCase;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@RequestBody AuthorRequest request) {
        Author author = authorUseCase.create(AuthorRequestMapper.INSTANCE.toAuthor(request));
        return new ResponseEntity<>(
                AuthorResponseMapper.INSTANCE.toAuthorResponse(author),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> findBooksByNameAndYear(
            @RequestParam String name,
            @RequestParam Integer year) {
        List<Book> books = bookUseCase.findByAuthorNameAndYear(name, year);
        List<BookResponse> response = books.stream()
                .map(BookResponseMapper.INSTANCE::toBookResponse)
                .toList();
        return ResponseEntity.ok(response);
    }
}
