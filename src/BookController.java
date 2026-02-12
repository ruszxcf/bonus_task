package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service){
        this.service = service;
    }

    @PostMapping
    public void addBook(@RequestBody Book book){
        service.addBook(book);
    }

    @GetMapping
    public List<Book> getBooks(){
        return service.getAllBooks();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id){
        service.deleteBook(id);
    }
}
