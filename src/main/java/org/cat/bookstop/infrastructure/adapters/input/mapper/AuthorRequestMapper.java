package org.cat.bookstop.infrastructure.adapters.input.mapper;

import org.cat.bookstop.domain.model.Author;
import org.cat.bookstop.infrastructure.adapters.input.dto.AuthorRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorRequestMapper {
    AuthorRequestMapper INSTANCE = Mappers.getMapper(AuthorRequestMapper.class);
    Author toAuthor(AuthorRequest request);
}
