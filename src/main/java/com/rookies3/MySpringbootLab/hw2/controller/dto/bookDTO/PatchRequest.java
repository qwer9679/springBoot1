package com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO;

import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public class PatchRequest {
    private String title;

    private String author;

    @Pattern(regexp = "^[0-9-]{10,17}$", message = "ISBN 형식이 올바르지 않습니다.")
    private String isbn;

    @PositiveOrZero(message = "가격은 0 이상이어야 합니다.")
    private Integer price;

    @Past(message = "출간일은 과거 날짜여야 합니다.")
    private LocalDate publishDate;

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getPrice() {
        return price;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }
}