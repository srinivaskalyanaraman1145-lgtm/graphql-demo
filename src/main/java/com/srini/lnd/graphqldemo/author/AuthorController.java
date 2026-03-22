package com.srini.lnd.graphqldemo.author;

import com.srini.lnd.graphqldemo.book.Book;
import com.srini.lnd.graphqldemo.book.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Controller
public class AuthorController {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public AuthorController(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @QueryMapping
    public List<Author> authors() {
        return authorRepository.findAll();
    }

//    @SchemaMapping
//    public List<Book> books(Author author) throws InterruptedException {
//        log.info("Fetching books for author: {}", author.getName());
//        Thread.sleep(1000);
//        return new ArrayList<>();
//    }

    @BatchMapping
    public List<List<Book>> books(List<Author> authorList) {
        log.info("Fetching books for authors: {}", authorList.size());

        List<Long> authorIds = authorList.stream().map(Author::getId).toList();
        List<Book> bookList = bookRepository.findBooksByAuthorIdIn(authorIds);

        Map<Long, List<Book>> bookMap = bookList.stream()
                .collect(Collectors.groupingBy(book -> book.getAuthor().getId()));

        return authorList.stream().map(author -> bookMap.getOrDefault(author.getId(),
                Collections.emptyList())).toList();
    }

    @QueryMapping
    public Author authorByInput(@Argument AuthorInput input) {
        log.info("Fetching author with id {} and name {}", input.id(), input.name());
        return authorRepository.findByIdAndName(input.id(), input.name())
                .orElseThrow(() -> new RuntimeException("Author not found with id " + input.id() + " and name " + input.name()));
    }


}
