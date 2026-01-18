package org.example.tpo04.Controller;

import org.example.tpo04.Model.Book;
import org.example.tpo04.Model.User;
import org.example.tpo04.Repository.UserRepository;
import org.example.tpo04.Service.BookService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/publisher")
public class PublisherController {
    private final BookService bookService;
    private final UserRepository userRepository;

    public PublisherController(BookService bookService, UserRepository userRepository) {
        this.bookService = bookService;
        this.userRepository = userRepository;
    }

    @GetMapping("/add-book")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", bookService.getAllAuthors());
        return "add-book";
    }

    @PostMapping("/add-book")
    public String addBook(@ModelAttribute Book book, Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        book.setPublisher(user.getPublisher());
        bookService.saveBook(book);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Book book = bookService.getBookEntityById(id);

        if (book == null) {
            return "redirect:/?error=notfound";
        }

        model.addAttribute("book", book);
        model.addAttribute("authors", bookService.getAllAuthors());
        return "edit-book";
    }

    @PostMapping("/edit")
    public String updateBook(@ModelAttribute Book book) {
        Book originalBook = bookService.getBookEntityById(book.getBookID());

        if (originalBook != null) {
            originalBook.setTitle(book.getTitle());
            originalBook.setIsbn(book.getIsbn());
            originalBook.setPrice(book.getPrice());
            originalBook.setPublicationYear(book.getPublicationYear());

            if (book.getAuthor() != null) {
                originalBook.setAuthor(book.getAuthor());
            }
            bookService.saveBook(originalBook);
        }
        return "redirect:/";
    }
}