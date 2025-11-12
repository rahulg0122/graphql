package com.demo.graphql.service;

import com.demo.graphql.entities.Book;
import com.demo.graphql.repositories.BookRepositories;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService{

    private final BookRepositories bookRepositories;
    public BookServiceImpl(BookRepositories bookRepositories) {
        this.bookRepositories = bookRepositories;
    }

    @Override
    public Book saveBook(Book book) {
        return bookRepositories.save(book);
    }

    @Override
    public Optional<Book> getBookById(int id) {
        return bookRepositories.findById(id);
    }



    @Override
    public List<Book> getAllBooks() {
       return bookRepositories.findAll();
    }

    public Optional<Book> getItemById(Integer id) {
        // Example: IDs 1-2 are Books, 3-4 are Magazines
        return bookRepositories.findById(id);
    }
}
