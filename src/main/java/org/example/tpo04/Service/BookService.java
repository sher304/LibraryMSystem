package org.example.tpo04.Service;

import org.example.tpo04.Model.BookDTO;
import org.example.tpo04.Repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.StreamSupport;

@Service
public class BookService {

    public final BookRepository bookRepository;
    private final BookDtoMapper bookDtoMapper;

    public BookService(BookRepository bookRepository, BookDtoMapper bookDtoMapper) {
        this.bookRepository = bookRepository;
        this.bookDtoMapper = bookDtoMapper;
    }

    public Iterable<BookDTO> getBooks(){
        return StreamSupport.stream(bookRepository.findAll().spliterator(), false)
                .map(bookDtoMapper::map).toList();
    }

    public Optional<BookDTO> getBookById(int id){
        return bookRepository.findById(id).map(bookDtoMapper::map);
    }

}
