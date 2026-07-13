package org.cat.bookstop.infrastructure.adapters.output;

import org.cat.bookstop.application.ports.output.BookPort;
import org.cat.bookstop.domain.model.Book;
import org.cat.bookstop.infrastructure.adapters.output.mapper.BookEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookAdapter implements BookPort {

    private final BookEntityRepository repository;
    private final AuthorEntityRepository authorEntityRepository;

    public BookAdapter(BookEntityRepository repository, AuthorEntityRepository authorRepository) {
        this.repository = repository;
        this.authorEntityRepository = authorRepository;
    }

    @Override
    public Book create(Book book) {
        BookEntity bookEntity = BookEntityMapper.INSTANCE.toBookEntity(book);
        AuthorEntity authorEntity = authorEntityRepository.getReferenceById(book.getAuthor().getId());
        bookEntity.setAuthor(authorEntity);

        BookEntity saved = repository.save(bookEntity);
        return BookEntityMapper.INSTANCE.toBook(saved);
    }

    @Override
    public List<Book>  findAll() {
        return repository.findAll()
                .stream()
                .map(BookEntityMapper.INSTANCE::toBook)
                .toList();
    }
}
