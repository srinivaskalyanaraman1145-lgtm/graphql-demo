package com.srini.lnd.graphqldemo.book;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findAllByTitleContainsIgnoreCase(String title);

    Arrays findAllByAuthorIdIn(List<Long> authorIds);

    List<Book> findBooksByAuthorIdIn(List<Long> authorIds);

    Optional<Book> findByTitleAndAuthorId(String title, Long authorId);

}
