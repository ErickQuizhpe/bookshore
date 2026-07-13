package org.cat.bookstop.infrastructure.adapters.input.mapper;

import org.cat.bookstop.domain.model.Book;
import org.cat.bookstop.infrastructure.adapters.input.dto.BookRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookRequestMapper {
    BookRequestMapper INSTANCE = Mappers.getMapper(BookRequestMapper.class);

    @Mapping(target = "author", ignore = true) // se arma en el controller con el authorId
    Book toBook(BookRequest request);
}
