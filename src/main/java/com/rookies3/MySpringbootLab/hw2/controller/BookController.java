package com.rookies3.MySpringbootLab.hw2.controller;

import com.rookies3.MySpringbootLab.hw2.controller.dto.bookDTO.*;
import com.rookies3.MySpringbootLab.hw2.service.BookService;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // 전체 도서 조회
    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // ID로 도서 조회
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // ISBN으로 도서 조회
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookResponse> getBookByIsbn(@PathVariable String isbn) {
        return ResponseEntity.ok(bookService.getBookByIsbn(isbn));
    }

    // 저자로 도서 검색
    @GetMapping("/search/author")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(
            @RequestParam String author) {

        return ResponseEntity.ok(bookService.getBooksByAuthor(author));
    }

    // 제목으로 도서 검색
    @GetMapping("/search/title")
    public ResponseEntity<List<BookResponse>> getBooksByTitle(
            @RequestParam String title) {

        return ResponseEntity.ok(bookService.getBooksByTitle(title));
    }

    // 도서 생성
    @PostMapping
    public ResponseEntity<BookResponse> createBook(
            @RequestBody @Valid BookCreateRequest request) {

        return ResponseEntity.ok(bookService.createBook(request));
    }

    // 도서 수정 (title, author, price, publishDate 변경 가능)
    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @RequestBody @Valid BookUpdateRequest request) {

        return ResponseEntity.ok(bookService.updateBook(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookResponse> patchBook(
            @PathVariable Long id,
            @RequestBody PatchRequest request) {

        return ResponseEntity.ok(bookService.patchBook(id, request));
    }

    @PatchMapping("/{id}/detail")
    public ResponseEntity<BookDetailResponse> patchBookDetail(
            @PathVariable Long id,
            @RequestBody BookDetailPatchRequest request) {

        return ResponseEntity.ok(bookService.patchBookDetail(id, request));
    }

    // 도서 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}