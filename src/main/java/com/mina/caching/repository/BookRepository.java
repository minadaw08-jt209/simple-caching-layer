package com.mina.caching.repository;

import com.mina.caching.model.Book;
import java.util.List;

public interface BookRepository {
    List<Book> findAll();
    Book save(Book book);
    Book update(Book book);
    void deleteById(int id);
}

