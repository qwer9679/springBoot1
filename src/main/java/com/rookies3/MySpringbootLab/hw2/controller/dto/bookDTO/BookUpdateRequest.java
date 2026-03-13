package com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO;

import com.rookies3.MySpringbootLab.hw2.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class BookUpdateRequest {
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
