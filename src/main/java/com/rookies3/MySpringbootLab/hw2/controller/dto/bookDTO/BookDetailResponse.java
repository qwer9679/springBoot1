package com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO;

import com.rookies3.MySpringbootLab.hw2.entity.BookDetail;

public class BookDetailResponse {
    private Long id;
    private String description;
    private String language;
    private Integer pageCount;
    private String publisher;
    private String coverImageUrl;
    private String edition;

    public static BookDetailResponse from(BookDetail detail) {

        BookDetailResponse response = new BookDetailResponse();

        response.id = detail.getId();
        response.description = detail.getDescription();
        response.language = detail.getLanguage();
        response.pageCount = detail.getPageCount();
        response.publisher = detail.getPublisher();
        response.coverImageUrl = detail.getCoverImageUrl();
        response.edition = detail.getEdition();

        return response;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getLanguage() {
        return language;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public String getEdition() {
        return edition;
    }
}
