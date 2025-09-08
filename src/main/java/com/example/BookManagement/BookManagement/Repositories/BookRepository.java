package com.example.BookManagement.BookManagement.Repositories;

import com.example.BookManagement.BookManagement.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {
}
