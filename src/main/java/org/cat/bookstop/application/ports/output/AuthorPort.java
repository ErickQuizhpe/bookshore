package org.cat.bookstop.application.ports.output;

import org.cat.bookstop.domain.model.Author;

import java.util.List;
import java.util.UUID;

public interface AuthorPort {
    Author create(Author author);
    List<Author> findAll();
    Author findById(UUID id);
}
