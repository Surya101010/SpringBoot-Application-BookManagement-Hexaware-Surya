package com.example.BookManagement.BookManagement.Service;

import com.example.BookManagement.BookManagement.DTO.BookDto;

import java.util.List;

public interface BookService {
     List<BookDto> getAllBooks();
     BookDto getBookById(Long id);
     BookDto createBook(BookDto bookDto);
     BookDto updateBook(Long id, BookDto bookDto);
     void deleteBook(Long id);
     boolean bookExists(Long id);
}
