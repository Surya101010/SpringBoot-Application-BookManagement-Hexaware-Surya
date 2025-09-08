package com.example.BookManagement.BookManagement;

import com.example.BookManagement.BookManagement.Entity.Book;
import com.example.BookManagement.BookManagement.Entity.User;
import com.example.BookManagement.BookManagement.Repositories.BookRepository;
import com.example.BookManagement.BookManagement.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        if (userRepository.count() == 0) {

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"))   ;
            admin.setRole("ADMIN");
            userRepository.save(admin);


            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole("USER");
            userRepository.save(user);

            System.out.println("Default users created:");
            System.out.println("Admin - Username: admin, Password: admin123");
            System.out.println("User - Username: user, Password: user123");
        }


        if (bookRepository.count() == 0) {
            Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925);
            Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 1960);
            Book book3 = new Book("1984", "George Orwell", 1949);

            bookRepository.save(book1);
            bookRepository.save(book2);
            bookRepository.save(book3);

            System.out.println("Sample books created");
        }
    }
}