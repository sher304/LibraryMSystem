# All Java Code for: TPO04

---

## File: `src/test/java/org/example/tpo04/Tpo04ApplicationTests.java`

```java
package org.example.tpo04;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Tpo04ApplicationTests {

    @Test
    void contextLoads() {
    }

}
```

---

## File: `src/main/java/org/example/tpo04/Tpo04Application.java`

```java
package org.example.tpo04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Tpo04Application {

    public static void main(String[] args) {
        SpringApplication.run(Tpo04Application.class, args);
    }

}
```

---

## File: `src/main/java/org/example/tpo04/Repository/AuthorRepository.java`

```java
package org.example.tpo04.Repository;

import org.springframework.data.repository.CrudRepository;
import pl.edu.pja.sladan.tpo_14.model.Author;

public interface AuthorRepository extends CrudRepository<Author, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Repository/BookRepository.java`

```java
package org.example.tpo04.Repository;

import org.springframework.data.repository.CrudRepository;
import pl.edu.pja.sladan.tpo_14.model.Book;

public interface BookRepository extends CrudRepository<Book, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Repository/GenreRepository.java`

```java
package org.example.tpo04.Repository;

import org.springframework.data.repository.CrudRepository;
import pl.edu.pja.sladan.tpo_14.model.Genre;

public interface GenreRepository extends CrudRepository<Genre, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Repository/PublisherRepository.java`

```java
package org.example.tpo04.Repository;

import org.springframework.data.repository.CrudRepository;
import pl.edu.pja.sladan.tpo_14.model.Publisher;

public interface PublisherRepository extends CrudRepository<Publisher, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Model/Author.java`

```java
package org.example.tpo04.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AuthorID")
    private Integer authorID;

    @Column(name = "FirstName")
    private String firstName;

    @Column(name = "LastName")
    private String lastName;

    @JsonIgnore
    @OneToMany(mappedBy = "author", fetch = FetchType.EAGER)
    private Set<Book> books = new LinkedHashSet<>();

    public Integer getAuthorID() {
        return authorID;
    }

    public void setAuthorID(Integer authorID) {
        this.authorID = authorID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Set<Book> getBooks() {
        return books;
    }

    public void setBooks(Set<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
```

---

## File: `src/main/java/org/example/tpo04/Model/Book.java`

```java
package org.example.tpo04.Model;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BookID")
    private Integer bookID;

    @Column(name = "Title")
    private String title;

    @Column(name = "ISBN")
    private String isbn;

    @Column(name = "PublicationYear")
    private Integer publicationYear;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "AuthorID")
    private Author author;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PublisherID")
    private Publisher publisher;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "BookGenre",
            joinColumns = { @JoinColumn(name = "bookID") },
            inverseJoinColumns = { @JoinColumn(name = "genreID") }
    )
    private Set<Genre> genres = new LinkedHashSet<>();

    public Integer getBookID() {
        return bookID;
    }

    public void setBookID(Integer bookID) {
        this.bookID = bookID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthorID(Author author) {
        this.author = author;
    }

    public Publisher getPublisher() {
        return publisher;
    }

    public void setPublisherID(Publisher publisher) {
        this.publisher = publisher;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookID=" + bookID +
                ", title=" + title +
                ", isbn=" + isbn +
                ", publicationYear=" + publicationYear +
                ", author=" + author.getFirstName() + " " + author.getLastName() +
                ", publisher=" + publisher.getPublisherName() + " " + publisher.getAddress() + " " + publisher.getCountry() +
                ", genres=" + genres +
                '}';
    }
}
```

---

## File: `src/main/java/org/example/tpo04/Model/BookDTO.java`

```java
package org.example.tpo04.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Set;

public class BookDTO {

    private Integer bookID;
    private String title;
    private String isbn;
    private Integer publicationYear;
    private String author;
    private String publisher;
    private Set<String> genres;

    public BookDTO() {}

    @JsonProperty("age")
    public int ageOfTheBook(){
        return LocalDate.now().getYear() - publicationYear;
    }

    public Integer getBookID() {
        return bookID;
    }

    public void setBookID(Integer bookID) {
        this.bookID = bookID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Set<String> getGenres() {
        return genres;
    }

    public void setGenres(Set<String> genres) {
        this.genres = genres;
    }
}
```

---

## File: `src/main/java/org/example/tpo04/Model/Genre.java`

```java
package org.example.tpo04.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GenreID")
    private Integer id;

    @Column(name = "GenreName")
    private String genreName;

    @JsonIgnore
    @ManyToMany(mappedBy = "genres", fetch = FetchType.EAGER)
    private Set<Book> books = new LinkedHashSet<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getGenreName() {
        return genreName;
    }

    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }

    public Set<Book> getBooks() {
        return books;
    }

    public void setBooks(Set<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return genreName;
    }
}
```

---

## File: `src/main/java/org/example/tpo04/Model/Publisher.java`

```java
package org.example.tpo04.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
public class Publisher {
    @Id
    @Column(name = "PublisherID")
    private Integer publisherID;

    @Column(name = "PublisherName")
    private String publisherName;

    @Column(name = "Address")
    private String address;

    @Column(name = "Country")
    private String country;

    @JsonIgnore
    @OneToMany(mappedBy = "publisher", fetch = FetchType.EAGER)
    private Set<Book> books = new LinkedHashSet<>();

    public Integer getPublisherID() {
        return publisherID;
    }

    public void setPublisherID(Integer publisherID) {
        this.publisherID = publisherID;
    }

    public String getPublisherName() {
        return publisherName;
    }

    public void setPublisherName(String publisherName) {
        this.publisherName = publisherName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Set<Book> getBooks() {
        return books;
    }

    public void setBooks(Set<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return publisherName + " " + address + " " + country;
    }
}
```

---

## File: `src/main/java/org/example/tpo04/Service/BookDtoMapper.java`

```java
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
```

---

## File: `src/main/java/org/example/tpo04/Service/BookService.java`

```java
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
```

---

