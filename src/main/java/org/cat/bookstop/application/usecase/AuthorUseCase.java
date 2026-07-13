package org.cat.bookstop.application.usecase;

import org.cat.bookstop.application.ports.input.IAuthorUseCase;
import org.cat.bookstop.application.ports.output.AuthorPort;
import org.cat.bookstop.domain.model.Author;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AuthorUseCase implements IAuthorUseCase {

    private final AuthorPort authorPort;

    public AuthorUseCase(AuthorPort authorPort) {
        this.authorPort = authorPort;
    }

    @Override
    public Author create(Author author) {
        return authorPort.create(author);
    }

    @Override
    public Author findById(UUID id){
        return authorPort.findById(id);
    }
}
