package com.rookies3.MySpringbootLab.hw2.dto;

import com.rookies3.MySpringbootLab.hw2.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class BookDTO {

    // 도서 생성 요청 DTO
    public static class BookCreateRequest {

        @NotBlank(message = "제목은 필수입니다.")
        private String title;

        @NotBlank(message = "저자는 필수입니다.")
        private String author;

        @NotBlank(message = "ISBN은 필수입니다.")
        private String isbn;

        @NotNull(message = "출판일자는 필수입니다.")
        private LocalDate publishDate;

        @NotNull(message = "가격은 필수입니다.")
        @Positive(message = "가격은 0보다 커야 합니다.")
        private Integer price;

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public String getIsbn() { return isbn; }
        public LocalDate getPublishDate() { return publishDate; }
        public Integer getPrice() { return price; }

        // DTO → Entity 변환
        public Book toEntity() {
            Book book = new Book();
            book.setTitle(title);
            book.setAuthor(author);
            book.setIsbn(isbn);
            book.setPublishDate(publishDate);
            book.setPrice(price);
            return book;
        }
    }

    // 도서 수정 요청 DTO
    public static class BookUpdateRequest {

        private String title;
        private String author;

        @Positive(message = "가격은 0보다 커야 합니다.")
        private Integer price;

        private LocalDate publishDate;

        private String isbn;

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public Integer getPrice() { return price; }
        public LocalDate getPublishDate() { return publishDate; }
        public String getIsbn() { return isbn; }
    }

    // 도서 응답 DTO
    public static class BookResponse {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public Long getId() { return id; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public String getIsbn() { return isbn; }
        public Integer getPrice() { return price; }
        public LocalDate getPublishDate() { return publishDate; }

        // Entity → DTO 변환
        public static BookResponse from(Book book) {
            BookResponse response = new BookResponse();
            response.id = book.getId();
            response.title = book.getTitle();
            response.author = book.getAuthor();
            response.isbn = book.getIsbn();
            response.price = book.getPrice();
            response.publishDate = book.getPublishDate();
            return response;
        }
    }
}
