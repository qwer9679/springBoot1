package com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO;

import com.rookies3.MySpringbootLab.hw2.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class BookResponse {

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
