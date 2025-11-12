package com.demo.graphql;

import com.demo.graphql.entities.Book;
import com.demo.graphql.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GraphQlApplication {



    public static void main(String[] args) {
        SpringApplication.run(GraphQlApplication.class, args);
    }


}
