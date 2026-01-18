package org.example.tpo04.Service;

import org.example.tpo04.Model.Book;
import org.example.tpo04.Model.BookDTO;
import org.example.tpo04.Model.Author;
import org.example.tpo04.Repository.BookRepository;
import org.example.tpo04.Repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.StreamSupport;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookDtoMapper bookDtoMapper;

    public BookService(BookRepository bookRepository,
                       AuthorRepository authorRepository,
                       BookDtoMapper bookDtoMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.bookDtoMapper = bookDtoMapper;
    }


    public Iterable<BookDTO> getBooks(){
        return StreamSupport.stream(bookRepository.findAll().spliterator(), false)
                .map(bookDtoMapper::map).toList();
    }

    public Optional<BookDTO> getBookById(int id){
        return bookRepository.findById(id).map(bookDtoMapper::map);
    }


    public Book getBookEntityById(Integer id) {
        return bookRepository.findById(id).orElse(null);
    }

    public void saveBook(Book book) {
        bookRepository.save(book);
    }

    public Iterable<Author> getAllAuthors() {
        return authorRepository.findAll();
    }
}