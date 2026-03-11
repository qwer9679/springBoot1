package com.rookies3.MySpringbootLab.hw2.service;

import com.rookies3.MySpringbootLab.hw2.dto.BookDTO;
import com.rookies3.MySpringbootLab.hw2.entity.Book;
import com.rookies3.MySpringbootLab.hw2.exception.BusinessException;
import com.rookies3.MySpringbootLab.hw2.repository.BookRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;

    public BookDTO.BookResponse updateBook(Long id, BookDTO.BookUpdateRequest request) {

        Book existBook = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));

        // 값이 존재하는 경우에만 수정
        if (request.getTitle() != null) {
            existBook.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            existBook.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            existBook.setPrice(request.getPrice());
        }

        if (request.getPublishDate() != null) {
            existBook.setPublishDate(request.getPublishDate());
        }

        // ISBN 수정이 필요한 경우
        if (request.getIsbn() != null) {
            existBook.setIsbn(request.getIsbn());
        }

        return BookDTO.BookResponse.from(existBook);
    }
}
