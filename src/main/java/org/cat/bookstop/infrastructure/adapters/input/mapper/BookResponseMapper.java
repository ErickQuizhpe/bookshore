package org.cat.bookstop.infrastructure.adapters.input.mapper;

import org.cat.bookstop.domain.model.Book;
import org.cat.bookstop.infrastructure.adapters.input.dto.BookResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(uses = AuthorResponseMapper.class)
public interface BookResponseMapper {
    BookResponseMapper INSTANCE = Mappers.getMapper(BookResponseMapper.class);

    BookResponse toBookResponse(Book book);

}
