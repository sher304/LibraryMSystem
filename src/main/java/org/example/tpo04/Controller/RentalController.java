package org.example.tpo04.Controller;

import org.example.tpo04.Service.RentalService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RentalController {
    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping("/rent/{bookId}")
    public String rentBook(@PathVariable Integer bookId, Authentication authentication) {
        rentalService.rentBook(authentication.getName(), bookId);
        return "redirect:/my-books";
    }

    @GetMapping("/my-books")
    public String showMyRentals(Model model, Authentication authentication) {
        model.addAttribute("rentals", rentalService.getUserRentals(authentication.getName()));
        return "my-books";
    }
}