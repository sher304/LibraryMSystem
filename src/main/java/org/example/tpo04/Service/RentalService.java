package org.example.tpo04.Service;

import org.example.tpo04.Model.Book;
import org.example.tpo04.Model.Rental;
import org.example.tpo04.Model.User;
import org.example.tpo04.Repository.BookRepository;
import org.example.tpo04.Repository.RentalRepository;
import org.example.tpo04.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RentalService {
    private final RentalRepository rentalRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public RentalService(RentalRepository rentalRepository, BookRepository bookRepository, UserRepository userRepository) {
        this.rentalRepository = rentalRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    public void rentBook(String username, Integer bookId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found in DB. Please Logout and Login again."));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book ID " + bookId + " not found."));
        Rental rental = new Rental(user, book);
        rentalRepository.save(rental);
    }

    public List<Rental> getUserRentals(String username) {
        return rentalRepository.findByUser_Username(username);
    }
}