package ru.vagapov.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vagapov.spring.dto.Book;
import ru.vagapov.spring.service.BookService;
import java.util.List;

@RestController
public class BookRestController {

    @Autowired
    private BookService bookService;

    @PostMapping(value = "/api/books")
    public ResponseEntity<Book> create(@RequestBody Book book) {
        bookService.createBook(book);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping(value = "/api/books")
    public ResponseEntity<List<Book>> read() {
        final List<Book> books = bookService.findAll();

        return books != null && !books.isEmpty()
                ? new ResponseEntity<>(books, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "/api/books/{id}")
    public ResponseEntity<Book> read(@PathVariable Long id) {
        final Book book = bookService.findBookById(id);

        return book != null
                ? new ResponseEntity<>(book, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping(value = "/api/books/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Book book) {
        bookService.updateBook(id, book);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping(value = "/api/books/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        bookService.deleteBook(id);

        return new ResponseEntity<>(HttpStatus.OK);
    }
}