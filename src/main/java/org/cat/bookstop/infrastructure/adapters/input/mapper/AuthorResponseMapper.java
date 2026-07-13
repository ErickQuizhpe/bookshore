package org.cat.bookstop.infrastructure.adapters.input.mapper;

import org.cat.bookstop.domain.model.Author;
import org.cat.bookstop.infrastructure.adapters.input.dto.AuthorResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthorResponseMapper {
    AuthorResponseMapper INSTANCE = Mappers.getMapper(AuthorResponseMapper.class);
    AuthorResponse toAuthorResponse(Author author);
}
