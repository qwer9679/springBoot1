package com.rookies3.MySpringbootLab.hw2.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.rookies3.MySpringbootLab.hw2.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    List<Book> findByAuthor(String author);

    List<Book> findByTitle(String title);

    boolean existsByIsbn(String isbn);

    @Query("select b from Book b left join fetch b.bookDetail where b.id = :id")
    Optional<Book> findByIdWithBookDetail(Long id);

    @Query("select b from Book b left join fetch b.bookDetail where b.isbn = :isbn")
    Optional<Book> findByIsbnWithBookDetail(String isbn);
}