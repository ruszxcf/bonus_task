package com.library.service;

import com.library.repository.BookRepository;
import com.library.model.Book;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo){
        this.repo = repo;
    }

    public void addBook(Book book){
        repo.save(book);
    }

    public List<Book> getAllBooks(){
        return repo.findAll();
    }

    public void deleteBook(int id){
        repo.delete(id);
    }
}
