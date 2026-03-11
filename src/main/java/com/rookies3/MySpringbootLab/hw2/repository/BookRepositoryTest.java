package com.rookies3.MySpringbootLab.hw2.repository;

import com.rookies3.MySpringbootLab.hw2.entity.Book;

import org.springframework.beans.factory.annotation.Autowired;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    void testCreateBook() {
        Book book = new Book(
                "Spring Boot Guide",
                "Tom",
                "111-222",
                LocalDate.now(),
                30000
        );
        bookRepository.save(book);

        System.out.println("도서 등록 완료: " + book.getTitle());
    }

    void testFindByIsbn() {
        Optional<Book> book = bookRepository.findByIsbn("111-222");

        book.ifPresent(b ->
                System.out.println("ISBN 조회 결과: " + b.getTitle())
        );
    }

    void testFindByAuthor() {
        List<Book> books = bookRepository.findByAuthor("Tom");

        books.forEach(b ->
                System.out.println("저자 조회 결과: " + b.getTitle())
        );
    }

    void testUpdateBook() {
        Optional<Book> optionalBook = bookRepository.findById(1L);

        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setPrice(35000);
            bookRepository.save(book);

            System.out.println("도서 가격 수정 완료");
        }
    }

    void testDeleteBook() {
        bookRepository.deleteById(1L);
        System.out.println("도서 삭제 완료");
    }
}