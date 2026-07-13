package org.cat.bookstop.infrastructure.adapters.input.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponse {
    private String title;
    private Integer publicationYear;
    private AuthorResponse author;
}
