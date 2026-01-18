package org.example.tpo04.Service;

import org.example.tpo04.Model.Book;
import org.example.tpo04.Model.BookDTO;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class BookDtoMapper {

    public BookDTO map(Book book) {
        BookDTO bookDTO = new BookDTO();
        bookDTO.setBookID(book.getBookID());
        bookDTO.setTitle(book.getTitle());
        bookDTO.setIsbn(book.getIsbn());
        bookDTO.setPublicationYear(book.getPublicationYear());
        bookDTO.setPrice(book.getPrice());

        String authorName = "Unknown Author";
        if (book.getAuthor() != null) {
            authorName = book.getAuthor().getFirstName();
            if (book.getAuthor().getLastName() != null) {
                authorName += " " + book.getAuthor().getLastName();
            }
        }
        bookDTO.setAuthor(authorName);

        String pubDetails = "Unknown Publisher";
        if (book.getPublisher() != null) {
            pubDetails = book.getPublisher().getPublisherName();
            if (book.getPublisher().getAddress() != null) {
                pubDetails += " " + book.getPublisher().getAddress();
            }
            if (book.getPublisher().getCountry() != null) {
                pubDetails += " " + book.getPublisher().getCountry();
            }
        }
        bookDTO.setPublisher(pubDetails);

        if (book.getGenres() != null) {
            bookDTO.setGenres(book.getGenres().stream()
                    .map(e -> e.getGenreName())
                    .collect(Collectors.toSet()));
        }
        return bookDTO;
    }
}
