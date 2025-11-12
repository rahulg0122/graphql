package com.demo.graphql.controller;

import com.demo.graphql.entities.Book;
import com.demo.graphql.service.BookService;
import graphql.GraphQLException;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BookController {

    private final BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @QueryMapping("allBooks")
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }
    @QueryMapping("getBooks")
    public Book getBookById(@Argument("bookId") Integer id){
        System.out.println("Received bookId: " + id);
        if (id == null) {
            throw new IllegalArgumentException("bookId cannot be null");
        }
        return bookService.getBookById(id).orElseThrow();
    }

    @QueryMapping("getItem")
    public Book getItemById(@Argument("itemId") Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("itemId cannot be null");
        }
        // Example: Return a Book or Magazine based on ID
        return bookService.getItemById(id).orElseThrow(() -> new GraphQLException("Item not found with id: " + id));
    }


}
