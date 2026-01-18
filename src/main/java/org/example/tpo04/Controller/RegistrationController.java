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
