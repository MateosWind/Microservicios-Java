package com.todoCode.PrBooks.PrBooksController;

import com.todoCode.PrBooks.PrBooksEntity.Book;
import com.todoCode.PrBooks.PrBooksEntity.CreateBookRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Book create( @RequestBody CreateBookRequest req) {
        return service.register(req);
    }

    @GetMapping("/by-author/{authorId}")
    public List<Book> listByAuthor(@PathVariable Long authorId) {
        return service.listByAuthor(authorId);
    }
}
