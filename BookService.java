package org.example.librarymvc.Service;

import org.example.librarymvc.Exception.BookAlreadyExistsException;
import org.example.librarymvc.Exception.BookNotFoundException;
import org.example.librarymvc.Model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();


    // ADD BOOK
    public String addBook(Book book) {

        boolean exists = books.stream()
                .anyMatch(b -> b.getBookId() == book.getBookId());

        if (exists) {
            throw new BookAlreadyExistsException(
                    "Book with ID " + book.getBookId() + " already exists"
            );
        }

        books.add(book);

        return "Book added successfully";
    }


    // GET ALL BOOKS
    public List<Book> getAllBooks() {

        return books;
    }


    // GET BOOK BY ID
    public Book getBookById(int id) {

        return books.stream()
                .filter(book -> book.getBookId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book with ID " + id + " not found"
                        )
                );
    }


    // UPDATE AVAILABILITY
    public String updateAvailability(int id, boolean available) {

        Book book = books.stream()
                .filter(b -> b.getBookId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book with ID " + id + " not found"
                        )
                );

        book.setAvailable(available);

        return available
                ? "Book is now available"
                : "Book is now not available";
    }


    // DELETE BOOK
    public String deleteBook(int id) {

        Book book = books.stream()
                .filter(b -> b.getBookId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book with ID " + id + " not found"
                        )
                );

        books.remove(book);

        return "Book deleted successfully";
    }
}
