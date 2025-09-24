package com.example.librarymanagement.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDTO {
    private Long id;
    private String title;
    private String isbn;
    private Integer publishedYear;
    private Long authorId;
    private String authorName;
    private Long categoryId;
    private String categoryName;
}
