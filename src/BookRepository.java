package com.library.repository;

import com.library.model.Book;
import java.util.List;

public interface BookRepository {

    void save(Book book);
    List<Book> findAll();
    void delete(int id);
}
