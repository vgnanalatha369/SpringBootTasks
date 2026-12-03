package com.college.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.college.library.dao.BookDAO;
import com.college.library.entity.Book;

@Service
public class BookService {

    private final BookDAO bookDAO;

    public BookService(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    private void validateCopies(Book book) {

        if (book.getTotalCopies() < 1) {
            throw new IllegalArgumentException(
                    "Total copies must be at least 1");
        }

        if (book.getAvailableCopies() < 0) {
            throw new IllegalArgumentException(
                    "Available copies cannot be negative");
        }

        if (book.getAvailableCopies() > book.getTotalCopies()) {
            throw new IllegalArgumentException(
                    "Available copies cannot exceed total copies");
        }
    }

    public Book addBook(Book book) {
        validateCopies(book);
        return bookDAO.save(book);
    }

    public List<Book> getAllBooks() {
        return bookDAO.findAll();
    }

    public Book getBookById(Long id) {
        return bookDAO.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found with ID: " + id));
    }

    public Book updateBook(Long id, Book book) {

        Book existingBook = getBookById(id);

        validateCopies(book);

        existingBook.setBookTitle(book.getBookTitle());
        existingBook.setAuthorName(book.getAuthorName());
        existingBook.setCategory(book.getCategory());
        existingBook.setPublisher(book.getPublisher());
        existingBook.setPrice(book.getPrice());
        existingBook.setTotalCopies(book.getTotalCopies());
        existingBook.setAvailableCopies(book.getAvailableCopies());

        return bookDAO.save(existingBook);
    }

    public String deleteBook(Long id) {

        getBookById(id);
        bookDAO.deleteById(id);

        return "Book deleted successfully";
    }

    public List<Book> getBooksByAuthor(String authorName) {
        return bookDAO.findByAuthorName(authorName);
    }

    public List<Book> getBooksByCategory(String category) {
        return bookDAO.findByCategory(category);
    }

    public List<Book> getAvailableBooks() {
        return bookDAO.findAvailableBooks();
    }

    public List<Book> getUnavailableBooks() {
        return bookDAO.findUnavailableBooks();
    }
}