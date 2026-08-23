package org.example.librarymvc.Controller;

import org.example.librarymvc.Model.Book;
import org.example.librarymvc.Service.BookService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private BookService bookService;


    // CONSTRUCTOR INJECTION
    public BookController(BookService bookService) {

        this.bookService = bookService;
    }


    // ADD BOOK
    @PostMapping
    public String addBook(
            @Valid @RequestBody Book book) {

        return bookService.addBook(book);
    }


    // GET ALL BOOKS
    @GetMapping
    public List<Book> getAllBooks() {

        return bookService.getAllBooks();
    }

    // GET BOOK BY ID
    @GetMapping("/{id}")
    public Book getBookById(
            @PathVariable int id) {

        return bookService.getBookById(id);
    }

    // UPDATE AVAILABILITY
    @PutMapping("/{id}/availability")
    public String updateAvailability(
            @PathVariable int id,
            @RequestParam boolean available) {

        return bookService.updateAvailability(id, available);
    }


    // DELETE BOOK
    @DeleteMapping("/{id}")
    public String deleteBook(
            @PathVariable int id) {

        return bookService.deleteBook(id);
    }
}
