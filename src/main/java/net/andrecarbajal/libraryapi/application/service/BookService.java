
package net.andrecarbajal.libraryapi.application.service;

import lombok.RequiredArgsConstructor;
import net.andrecarbajal.libraryapi.domain.author.Author;
import net.andrecarbajal.libraryapi.domain.author.AuthorRepository;
import net.andrecarbajal.libraryapi.domain.book.Book;
import net.andrecarbajal.libraryapi.domain.book.BookRecord;
import net.andrecarbajal.libraryapi.domain.book.BookRepository;
import net.andrecarbajal.libraryapi.domain.category.Category;
import net.andrecarbajal.libraryapi.domain.publisher.Publisher;
import net.andrecarbajal.libraryapi.domain.publisher.PublisherRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final PublisherRepository publisherRepository;

    @Transactional
    public Book createBook(BookRecord data) {
        Author author = authorRepository.findById(data.authorId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Author not found"));

        Publisher publisher = publisherRepository.findById(data.publisherId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Publisher not found"));

        Category category = parseCategory(data.category());

        Book book = Book.builder()
                .title(data.title())
                .author(author)
                .publisher(publisher)
                .publication_time(data.publicationTime())
                .category(category)
                .description(data.description())
                .available(data.available())
                .build();

        return bookRepository.save(book);
    }

    @Transactional
    public Book updateBook(Long id, BookRecord data) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"));

        Author author = authorRepository.findById(data.authorId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Author not found"));

        Publisher publisher = publisherRepository.findById(data.publisherId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Publisher not found"));

        Category category = parseCategory(data.category());

        book.setTitle(data.title());
        book.setAuthor(author);
        book.setPublisher(publisher);
        book.setPublication_time(data.publicationTime());
        book.setCategory(category);
        book.setDescription(data.description());
        book.setAvailable(data.available());

        return bookRepository.save(book);
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"));

        bookRepository.delete(book);
    }

    @Transactional(readOnly = true)
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Book getBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"));
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthor(String name, String lastName) {
        boolean hasName = isProvided(name);
        boolean hasLastName = isProvided(lastName);

        if (hasName && hasLastName) {
            return authorRepository.findByNameAndLastName(name, lastName)
                    .map(bookRepository::findByAuthor)
                    .orElse(List.of());
        }

        if (hasName) {
            return authorRepository.findByName(name)
                    .map(bookRepository::findByAuthor)
                    .orElse(List.of());
        }

        if (hasLastName) {
            return authorRepository.findByLastName(lastName)
                    .map(bookRepository::findByAuthor)
                    .orElse(List.of());
        }

        return List.of();
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByPublisher(String name) {
        return publisherRepository.findByName(name)
                .map(bookRepository::findByPublisher)
                .orElse(List.of());
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByCategory(Category category) {
        return bookRepository.findByCategory(category);
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByAvailability(Boolean available) {
        return bookRepository.findByAvailable(available);
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByFilter(
            String authorName,
            String publisherName,
            String title,
            String category,
            String available) {

        List<Book> books = bookRepository.findAll();

        if (isProvided(authorName)) {
            Author author = authorRepository.findByName(authorName)
                    .orElse(null);

            if (author == null) {
                return List.of();
            }

            books = books.stream()
                    .filter(book -> author.equals(book.getAuthor()))
                    .toList();
        }

        if (isProvided(publisherName)) {
            Publisher publisher = publisherRepository.findByName(publisherName)
                    .orElse(null);

            if (publisher == null) {
                return List.of();
            }

            books = books.stream()
                    .filter(book -> publisher.equals(book.getPublisher()))
                    .toList();
        }

        if (isProvided(title)) {
            books = books.stream()
                    .filter(book -> title.equals(book.getTitle()))
                    .toList();
        }

        if (isProvided(category)) {
            Category categoryEnum = parseCategory(category);

            books = books.stream()
                    .filter(book -> categoryEnum.equals(book.getCategory()))
                    .toList();
        }

        if (isProvided(available)) {
            if (!available.equalsIgnoreCase("true")
                    && !available.equalsIgnoreCase("false")) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid availability value. Use true or false");
            }

            Boolean availableBoolean = Boolean.valueOf(available);

            books = books.stream()
                    .filter(book -> availableBoolean.equals(book.getAvailable()))
                    .toList();
        }

        return books;
    }

    private boolean isProvided(String value) {
        return value != null
                && !value.isBlank()
                && !value.equalsIgnoreCase("null");
    }

    private Category parseCategory(String category) {
        try {
            return Category.valueOf(category.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException | NullPointerException exception) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid book category");
        }
    }
}
