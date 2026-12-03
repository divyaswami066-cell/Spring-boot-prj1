
package com.example.demo.DAO;

import com.example.demo.Model.BookEntity;
import com.example.demo.Repository.BookRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookDAO {

    private final BookRepository bookRepository;

    public BookDAO(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookEntity save(BookEntity book) {
        return bookRepository.save(book);
    }

    public List<BookEntity> findAll() {
        return bookRepository.findAll();
    }

    public Optional<BookEntity> findById(int id) {
        return bookRepository.findById(id);
    }

    public void deleteById(int id) {
        bookRepository.deleteById(id);
    }

    public List<BookEntity> findByAuthor(String author) {
        return bookRepository
                .findByAuthorNameContainingIgnoreCase(author);
    }

    public List<BookEntity> findByCategory(String category) {
        return bookRepository
                .findByCategoryContainingIgnoreCase(category);
    }

    public List<BookEntity> findAvailableBooks() {
        return bookRepository.findByAvailableCopiesGreaterThan(0);
    }

    public List<BookEntity> findUnavailableBooks() {
        return bookRepository.findByAvailableCopies(0);
    }
}
