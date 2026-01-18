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

import org.example.tpo04.Model.Author;
import org.springframework.data.repository.CrudRepository;


public interface AuthorRepository extends CrudRepository<Author, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Repository/BookRepository.java`

```java
package org.example.tpo04.Repository;

import org.example.tpo04.Model.Book;
import org.springframework.data.repository.CrudRepository;


public interface BookRepository extends CrudRepository<Book, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Repository/GenreRepository.java`

```java
package org.example.tpo04.Repository;

import org.example.tpo04.Model.Genre;
import org.springframework.data.repository.CrudRepository;

public interface GenreRepository extends CrudRepository<Genre, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Repository/PublisherRepository.java`

```java
package org.example.tpo04.Repository;

import org.example.tpo04.Model.Publisher;
import org.springframework.data.repository.CrudRepository;

public interface PublisherRepository extends CrudRepository<Publisher, Integer> {
}
```

---

## File: `src/main/java/org/example/tpo04/Repository/UserRepository.java`

```java
package org.example.tpo04.Repository;

import org.example.tpo04.Model.User;
import org.springframework.data.repository.CrudRepository;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
```

---

## File: `src/main/java/org/example/tpo04/Auth/PasswordConfig.java`

```java
package org.example.tpo04.Auth;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class PasswordConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        Map<String, PasswordEncoder> encoders = new HashMap<>();
        encoders.put("bcrypt", new BCryptPasswordEncoder());
        encoders.put("scrypt", SCryptPasswordEncoder.defaultsForSpringSecurity_v5_8());
        encoders.put("argon2", Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8());
        encoders.put("pbkdf2", Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8());
        return new DelegatingPasswordEncoder("bcrypt", encoders);
    }
}
```

---

## File: `src/main/java/org/example/tpo04/Auth/SecurityConfig.java`

```java
package org.example.tpo04.Auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/home", "/register/**", "/css/**", "/js/**").permitAll() // Unregistered access [cite: 11]
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/librarian/**").hasAnyRole("LIBRARIAN", "ADMIN")
                        .requestMatchers("/publisher/**").hasAnyRole("PUBLISHER", "LIBRARIAN", "ADMIN") // Inheritance [cite: 13]
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                )
                .logout(logout -> logout.permitAll());

        return http.build();
    }


}
```

---

## File: `src/main/java/org/example/tpo04/Controller/HomeController.java`

```java
package org.example.tpo04.Controller;

import org.example.tpo04.Service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final BookService bookService;

    public HomeController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("books", bookService.getBooks());
        return "home";
    }
}
```

---

## File: `src/main/java/org/example/tpo04/Controller/RegistrationController.java`

```java
package org.example.tpo04.Controller;

import org.example.tpo04.Service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/register")
public class RegistrationController {
    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping("/reader")
    public String showReaderForm() {
        return "register-reader";
    }

    @PostMapping("/reader")
    public String processReaderRegistration(@RequestParam String username, @RequestParam String password) {
        registrationService.registerReader(username, password);
        return "redirect:/login";
    }

    @GetMapping("/publisher")
    public String showPublisherForm() {
        return "register-publisher";
    }

    @PostMapping("/publisher")
    public String processPublisherRegistration(@RequestParam String username,
                                               @RequestParam String password,
                                               @RequestParam String publisherName,
                                               @RequestParam String address,
                                               @RequestParam String country) {
        registrationService.registerPublisher(username, password, publisherName, address, country);
        return "redirect:/login";
    }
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

    @Column(name = "price")
    private double price;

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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer publisherID;

    @Column(name = "name")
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

## File: `src/main/java/org/example/tpo04/Model/User.java`

```java
package org.example.tpo04.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "security_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;

    @OneToOne
    @JoinColumn(name = "publisher_id")
    private Publisher publisher;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Publisher getPublisher() { return publisher; }
    public void setPublisher(Publisher publisher) { this.publisher = publisher; }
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

## File: `src/main/java/org/example/tpo04/Service/RegistrationService.java`

```java
package org.example.tpo04.Service;

import org.example.tpo04.Model.Publisher;
import org.example.tpo04.Model.User;
import org.example.tpo04.Repository.PublisherRepository;
import org.example.tpo04.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
public class RegistrationService {
    private final UserRepository userRepository;
    private final PublisherRepository publisherRepository;
    private final PasswordEncoder passwordEncoder;
    private final Random random = new Random();

    public RegistrationService(UserRepository userRepository, PublisherRepository publisherRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.publisherRepository = publisherRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void registerReader(String username, String rawPassword) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(hashPasswordRandomly(rawPassword));
        user.setRole("ROLE_READER");
        userRepository.save(user);
    }

    @Transactional
    public void registerPublisher(String username, String rawPassword, String publisherName, String address, String country) {
        Publisher publisher = new Publisher();
        publisher.setPublisherName(publisherName);
        publisher.setAddress(address);
        publisher.setCountry(country);
        publisherRepository.save(publisher);

        User user = new User();
        user.setUsername(username);
        user.setPassword(hashPasswordRandomly(rawPassword));
        user.setRole("ROLE_PUBLISHER");
        user.setPublisher(publisher);
        userRepository.save(user);
    }

    private String hashPasswordRandomly(String rawPassword) {
        String[] prefixes = {"{bcrypt}", "{scrypt}", "{argon2}", "{pbkdf2}"};
        String selectedPrefix = prefixes[random.nextInt(prefixes.length)];
        return passwordEncoder.encode(selectedPrefix + rawPassword);
    }
}
```

---

