
package net.andrecarbajal.libraryapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import net.andrecarbajal.libraryapi.application.service.BookService;
import net.andrecarbajal.libraryapi.domain.book.Book;
import net.andrecarbajal.libraryapi.domain.book.BookRecord;
import net.andrecarbajal.libraryapi.domain.category.Category;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Book Controller")
@RestController
@RequestMapping("/api/v1/book")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    @Operation(summary = "Create a new book")
    public ResponseEntity<Book> createBook(@RequestBody BookRecord data) {
        return ResponseEntity.ok(bookService.createBook(data));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a book by ID")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody BookRecord data) {

        return ResponseEntity.ok(bookService.updateBook(id, data));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a book by ID")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @Operation(summary = "Get all books")
    public ResponseEntity<List<Book>> getBooks() {
        return ResponseEntity.ok(bookService.getBooks());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a book by ID")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBook(id));
    }

    @GetMapping("/author/{name}/{lastName}")
    @Operation(summary = "Get books by author's name and last name")
    public ResponseEntity<List<Book>> getBooksByAuthor(
            @PathVariable String name,
            @PathVariable String lastName) {

        return ResponseEntity.ok(
                bookService.getBooksByAuthor(name, lastName));
    }

    @GetMapping("/publisher/{name}")
    @Operation(summary = "Get books by publisher")
    public ResponseEntity<List<Book>> getBooksByPublisher(
            @PathVariable String name) {

        return ResponseEntity.ok(
                bookService.getBooksByPublisher(name));
    }

    @GetMapping("/title/{title}")
    @Operation(summary = "Get books by title")
    public ResponseEntity<List<Book>> getBooksByTitle(
            @PathVariable String title) {

        return ResponseEntity.ok(
                bookService.getBooksByTitle(title));
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Get books by category")
    public ResponseEntity<List<Book>> getBooksByCategory(
            @PathVariable Category category) {

        return ResponseEntity.ok(
                bookService.getBooksByCategory(category));
    }

    @GetMapping("/available/{available}")
    @Operation(summary = "Get books by availability")
    public ResponseEntity<List<Book>> getBooksByAvailability(
            @PathVariable Boolean available) {

        return ResponseEntity.ok(
                bookService.getBooksByAvailability(available));
    }

    @GetMapping("/filter/{authorName}/{publisherName}/{title}/{category}/{available}")
    @Operation(summary = "Get books by filtering criteria (null for no filter)")
    public ResponseEntity<List<Book>> getBooksByFilter(
            @PathVariable String authorName,
            @PathVariable String publisherName,
            @PathVariable String title,
            @PathVariable String category,
            @PathVariable String available) {

        return ResponseEntity.ok(
                bookService.getBooksByFilter(
                        authorName,
                        publisherName,
                        title,
                        category,
                        available));
    }
}
