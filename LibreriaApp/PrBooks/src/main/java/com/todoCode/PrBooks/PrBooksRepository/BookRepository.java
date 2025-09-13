package com.todoCode.PrBooks.PrBooksRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todoCode.PrBooks.PrBooksEntity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, String>{
    List<Book> findByAuthorIdsContains(Long authorId);
}
