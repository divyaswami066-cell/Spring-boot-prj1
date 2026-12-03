
package com.example.demo.Service;

import com.example.demo.DAO.BookDAO;
import com.example.demo.Model.BookEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookDAO bookDAO;

    public BookService(BookDAO bookDAO) {
        this.bookDAO = bookDAO;
    }

    private void validateBook(BookEntity book) {

        if (book.getBookTitle() == null
                || book.getBookTitle().isBlank()) {
            throw new IllegalArgumentException(
                    "Book title is required");
        }

        if (book.getPrice() == null || book.getPrice() < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative");
        }

        if (book.getTotalCopies() == null
                || book.getTotalCopies() < 0) {
            throw new IllegalArgumentException(
                    "Total copies cannot be negative");
        }

        if (book.getAvailableCopies() == null
                || book.getAvailableCopies() < 0
                || book.getAvailableCopies()
                > book.getTotalCopies()) {
            throw new IllegalArgumentException(
                    "Available copies must be between 0 and total copies");
        }
    }

    public BookEntity addBook(BookEntity book) {
        validateBook(book);
        return bookDAO.save(book);
    }

    public List<BookEntity> getAllBooks() {
        return bookDAO.findAll();
    }

    public BookEntity getBookById(int id) {
        return bookDAO.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Book not found"));
    }

    public BookEntity updateBook(int id, BookEntity updatedBook) {

        BookEntity existingBook = getBookById(id);
        validateBook(updatedBook);

        existingBook.setBookTitle(updatedBook.getBookTitle());
        existingBook.setAuthorName(updatedBook.getAuthorName());
        existingBook.setCategory(updatedBook.getCategory());
        existingBook.setPublisher(updatedBook.getPublisher());
        existingBook.setPrice(updatedBook.getPrice());
        existingBook.setTotalCopies(updatedBook.getTotalCopies());
        existingBook.setAvailableCopies(
                updatedBook.getAvailableCopies());

        return bookDAO.save(existingBook);
    }

    public String deleteBook(int id) {
        getBookById(id);
        bookDAO.deleteById(id);
        return "Book deleted successfully";
    }

    public List<BookEntity> getBooksByAuthor(String author) {
        return bookDAO.findByAuthor(author);
    }

    public List<BookEntity> getBooksByCategory(String category) {
        return bookDAO.findByCategory(category);
    }

    public List<BookEntity> getAvailableBooks() {
        return bookDAO.findAvailableBooks();
    }

    public List<BookEntity> getUnavailableBooks() {
        return bookDAO.findUnavailableBooks();
    }
}
