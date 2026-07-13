package org.cat.bookstop.application.ports.input;

import org.cat.bookstop.domain.model.Author;

import java.util.UUID;

public interface IAuthorUseCase {
    Author create(Author author);
    Author findById(UUID id);
}
