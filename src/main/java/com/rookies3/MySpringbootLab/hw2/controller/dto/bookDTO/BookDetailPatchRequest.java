package com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO;

import com.rookies3.MySpringbootLab.hw2.entity.BookDetail;

public class BookDetailPatchRequest {

    private String description;
    private String language;
    private Integer pageCount;
    private String publisher;
    private String coverImageUrl;
    private String edition;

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