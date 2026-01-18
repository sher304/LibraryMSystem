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
        bookDTO.setPublisher(book.getPublisher().getPublisherName() + " " + book.getPublisher().getAddress() + " " + book.getPublisher().getCountry());
        bookDTO.setAuthor(book.getAuthor().getFirstName() + " " + book.getAuthor().getLastName());
        bookDTO.setGenres(book.getGenres().stream().map(e -> e.getGenreName()).collect(Collectors.toSet()));
        return bookDTO;
    }

}
