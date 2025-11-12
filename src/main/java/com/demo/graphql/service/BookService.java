package com.demo.graphql.service;

import com.demo.graphql.entities.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {

    Book saveBook(Book book);

    Optional<Book> getBookById(int id);

    Optional<Book> getItemById(Integer id);


    List<Book> getAllBooks();
}
