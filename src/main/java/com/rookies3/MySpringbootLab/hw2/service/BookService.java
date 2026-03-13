package com.rookies3.MySpringbootLab.hw2.service;

import com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO.*;
import com.rookies3.MySpringbootLab.hw2.entity.Book;
import com.rookies3.MySpringbootLab.hw2.exception.BusinessException;
import com.rookies3.MySpringbootLab.hw2.repository.BookRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository bookRepository;

    // 모든 도서 조회
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookResponse::from)
                .collect(Collectors.toList());
    }

    // ID로 도서 조회
    public BookResponse getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));

        return BookResponse.from(book);
    }

    // ISBN으로 조회
    public BookResponse getBookByIsbn(String isbn) {

        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new BusinessException("ISBN에 해당하는 도서가 없습니다.", HttpStatus.NOT_FOUND));

        return BookResponse.from(book);
    }

    // 저자로 도서 목록 조회
    public List<BookResponse> getBooksByAuthor(String author) {

        return bookRepository.findByAuthor(author)
                .stream()
                .map(BookResponse::from)
                .collect(Collectors.toList());
    }

    // 도서 생성
    @Transactional
    public BookResponse createBook(BookCreateRequest request) {

        Book book = request.toEntity();

        Book savedBook = bookRepository.save(book);

        return BookResponse.from(savedBook);
    }

    // 도서 수정 (값이 있는 필드만 수정)
    @Transactional
    public BookResponse updateBook(Long id, BookUpdateRequest request) {

        Book existBook = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));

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

        if (request.getIsbn() != null) {
            existBook.setIsbn(request.getIsbn());
        }

        return BookResponse.from(existBook);
    }

    // 도서 삭제
    @Transactional
    public void deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            throw new BusinessException("삭제할 도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND);
        }

        bookRepository.deleteById(id);
    }
}
