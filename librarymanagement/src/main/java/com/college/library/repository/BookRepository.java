package com.college.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.library.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorName(String authorName);

    List<Book> findByCategory(String category);

    List<Book> findByAvailableCopiesGreaterThan(int copies);

    List<Book> findByAvailableCopies(int copies);
}