package org.example.tpo04.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private LocalDateTime rentalDate;

    public Rental() { this.rentalDate = LocalDateTime.now(); }
    public Rental(User user, Book book) {
        this.user = user;
        this.book = book;
        this.rentalDate = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDateTime getRentalDate() { return rentalDate; }
}