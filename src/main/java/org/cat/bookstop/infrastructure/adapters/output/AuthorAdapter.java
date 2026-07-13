package org.cat.bookstop.infrastructure.adapters.output;

import org.cat.bookstop.application.ports.output.AuthorPort;
import org.cat.bookstop.domain.model.Author;
import org.cat.bookstop.infrastructure.adapters.output.mapper.AuthorEntityMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class AuthorAdapter implements AuthorPort {

    private final AuthorEntityRepository repository;

    public AuthorAdapter(AuthorEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Author create(Author author) {
        AuthorEntity authorEntity = repository.save(
                AuthorEntityMapper.INSTANCE.toAuthorEntity(author)
        );
        return AuthorEntityMapper.INSTANCE.toAuthor(authorEntity);
    }

    @Override
    public List<Author> findAll() {
        return repository.findAll()
                .stream()
                .map(AuthorEntityMapper.INSTANCE::toAuthor)
                .toList();
    }

    @Override
    public Author findById(UUID id) {
        return repository.findById(id)
                .map(AuthorEntityMapper.INSTANCE::toAuthor)
                .orElse(null);
    }
}