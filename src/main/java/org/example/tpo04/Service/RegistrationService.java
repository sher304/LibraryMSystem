package org.example.tpo04.Service;

import org.example.tpo04.Model.Publisher;
import org.example.tpo04.Model.User;
import org.example.tpo04.Repository.PublisherRepository;
import org.example.tpo04.Repository.UserRepository;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final PublisherRepository publisherRepository;
    private final Random random = new Random();

    public RegistrationService(UserRepository userRepository, PublisherRepository publisherRepository) {
        this.userRepository = userRepository;
        this.publisherRepository = publisherRepository;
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

    private String hashPasswordRandomly(String password) {
        int choice = random.nextInt(4);
        if (choice == 0) {
            return "{bcrypt}" + new BCryptPasswordEncoder().encode(password);
        } else if (choice == 1) {
            return "{scrypt}" + SCryptPasswordEncoder.defaultsForSpringSecurity_v5_8().encode(password);
        } else if (choice == 2) {
            return "{argon2}" + Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8().encode(password);
        } else {
            return "{pbkdf2}" + Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8().encode(password);
        }
    }
}