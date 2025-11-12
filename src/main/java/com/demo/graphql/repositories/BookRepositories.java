package com.demo.graphql.repositories;

import com.demo.graphql.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepositories extends JpaRepository<Book, Integer>{


}
