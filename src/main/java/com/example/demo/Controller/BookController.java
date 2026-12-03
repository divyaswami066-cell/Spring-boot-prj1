
package com.example.demo.Controller;

import com.example.demo.Model.BookEntity;
import com.example.demo.Service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public BookEntity addBook(@RequestBody BookEntity book) {
        return bookService.addBook(book);
    }

    @GetMapping
    public List<BookEntity> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookEntity getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public BookEntity updateBook(
            @PathVariable int id,
            @RequestBody BookEntity book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        return bookService.deleteBook(id);
    }

    @GetMapping("/author/{authorName}")
    public List<BookEntity> getBooksByAuthor(
            @PathVariable String authorName) {
        return bookService.getBooksByAuthor(authorName);
    }

    @GetMapping("/category/{category}")
    public List<BookEntity> getBooksByCategory(
            @PathVariable String category) {
        return bookService.getBooksByCategory(category);
    }

    @GetMapping("/available")
    public List<BookEntity> getAvailableBooks() {
        return bookService.getAvailableBooks();
    }

    @GetMapping("/unavailable")
    public List<BookEntity> getUnavailableBooks() {
        return bookService.getUnavailableBooks();
    }
}
