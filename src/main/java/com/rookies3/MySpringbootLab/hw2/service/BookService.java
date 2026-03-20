package com.rookies3.MySpringbootLab.hw2.service;

import com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO.*;
import com.rookies3.MySpringbootLab.hw2.entity.Book;
import com.rookies3.MySpringbootLab.hw2.entity.BookDetail;
import com.rookies3.MySpringbootLab.hw2.exception.BusinessException;
import com.rookies3.MySpringbootLab.hw2.repository.BookRepository;
import com.rookies3.MySpringbootLab.hw2.repository.BookDetailRepository;
import com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO.BookDetailResponse;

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
    private final BookDetailRepository bookDetailRepository;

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

        validateDuplicateIsbn(request.getIsbn());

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

    public void validateDuplicateIsbn(String isbn) {
        if (bookRepository.existsByIsbn(isbn)) {
            throw new BusinessException("이미 존재하는 ISBN입니다.", HttpStatus.CONFLICT);
        }
    }

    public List<BookResponse> getBooksByTitle(String title) {

        return bookRepository.findByTitle(title)
                .stream()
                .map(BookResponse::from)
                .collect(Collectors.toList());
    }

    @Transactional
    public BookResponse patchBook(Long id, PatchRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BusinessException("도서를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));

        if (request.getTitle() != null) {
            book.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            book.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            book.setPrice(request.getPrice());
        }

        if (request.getPublishDate() != null) {
            book.setPublishDate(request.getPublishDate());
        }

        if (request.getIsbn() != null) {

            if (!book.getIsbn().equals(request.getIsbn())
                    && bookRepository.existsByIsbn(request.getIsbn())) {

                throw new BusinessException("이미 존재하는 ISBN입니다.", HttpStatus.CONFLICT);
            }

            book.setIsbn(request.getIsbn());
        }

        return BookResponse.from(book);
    }

    @Transactional
    public BookDetailResponse patchBookDetail(Long bookId, BookDetailPatchRequest request) {

        BookDetail detail = bookDetailRepository.findByBookId(bookId)
                .orElseThrow(() ->
                        new BusinessException("도서 상세 정보를 찾을 수 없습니다.", HttpStatus.NOT_FOUND));

        if (request.getDescription() != null) {
            detail.setDescription(request.getDescription());
        }

        if (request.getLanguage() != null) {
            detail.setLanguage(request.getLanguage());
        }

        if (request.getPageCount() != null) {
            detail.setPageCount(request.getPageCount());
        }

        if (request.getPublisher() != null) {
            detail.setPublisher(request.getPublisher());
        }

        if (request.getCoverImageUrl() != null) {
            detail.setCoverImageUrl(request.getCoverImageUrl());
        }

        if (request.getEdition() != null) {
            detail.setEdition(request.getEdition());
        }

        return BookDetailResponse.from(detail);
    }
}
