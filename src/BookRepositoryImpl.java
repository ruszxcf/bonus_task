package com.library.repository;

import com.library.model.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class BookRepositoryImpl implements BookRepository {

    private final JdbcTemplate jdbc;

    public BookRepositoryImpl(JdbcTemplate jdbc){
        this.jdbc = jdbc;
    }

    @Override
    public void save(Book book){
        jdbc.update(
                "INSERT INTO books(title,author,price,type) VALUES (?,?,?,?)",
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getClass().getSimpleName()
        );
    }

    @Override
    public List<Book> findAll(){
        return jdbc.query("SELECT * FROM books",
                (rs,i)-> new PrintedBook(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price"),
                        0
                ));
    }

    @Override
    public void delete(int id){
        jdbc.update("DELETE FROM books WHERE id=?",id);
    }
}
