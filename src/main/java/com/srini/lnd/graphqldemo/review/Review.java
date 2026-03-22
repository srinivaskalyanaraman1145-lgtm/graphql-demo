package com.srini.lnd.graphqldemo.review;

import com.srini.lnd.graphqldemo.book.Book;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer rating;  // 1-5 stars
    private String comment;
    private LocalDateTime createdAt;
    private String reviewerName;
    private Boolean verified;  // verified purchase

    @ManyToOne(fetch = FetchType.LAZY)
    private Book book;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

}
