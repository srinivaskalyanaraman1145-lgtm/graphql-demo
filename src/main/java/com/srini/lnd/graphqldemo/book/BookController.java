package com.srini.lnd.graphqldemo.book;

import com.srini.lnd.graphqldemo.author.Author;
import com.srini.lnd.graphqldemo.author.AuthorRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.Optional;

@Controller
@Slf4j
public class BookController {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookController(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @QueryMapping
    public Optional<Book> bookById(@Argument Long id) {
        log.info("Fetching book with ID: {}", id);
        return bookRepository.findById(id);
    }

    @MutationMapping
    public Book addBook(@Argument BookDto bookDto) {
        log.info("Creating book with title: {} and authorId: {}", bookDto.title(), bookDto.authorId());

        // Return existing book if same title + author already exists
        Optional<Book> existing = bookRepository.findByTitleAndAuthorId(bookDto.title(), bookDto.authorId());
        if (existing.isPresent()) {
            log.info("Book already exists with title: {} and authorId: {}, returning existing entry.", bookDto.title(), bookDto.authorId());
            return existing.get();
        }

        Author author = authorRepository.findById(bookDto.authorId())
                .orElseThrow(() -> new RuntimeException("Author not found with ID: " + bookDto.authorId()));

        Book book = new Book();
        book.setTitle(bookDto.title());
        book.setAuthor(author);
        return bookRepository.save(book);
    }

}
