package org.cat.bookstop.infrastructure.adapters.output.mapper;

import org.cat.bookstop.domain.model.Book;
import org.cat.bookstop.infrastructure.adapters.output.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(uses = AuthorEntityMapper.class)
public interface BookEntityMapper {
    BookEntityMapper INSTANCE = Mappers.getMapper(BookEntityMapper.class);

    BookEntity toBookEntity(Book book);
    Book toBook(BookEntity bookEntity);
}
