package com.mina.caching.repository;

import com.mina.caching.model.Book;

import java.util.ArrayList;
import java.util.List;

public class InMemoryBookRepository implements BookRepository {

    private final List<Book> db = new ArrayList<>();

    @Override
    public List<Book> findAll() {
        System.out.println("[DB] findAll() called");
        return new ArrayList<>(db); // возвращаем копию
    }

    @Override
    public Book save(Book book) {
        System.out.println("[DB] save() called");
        db.add(book);
        return book;
    }

    @Override
    public Book update(Book book) {
        System.out.println("[DB] update() called");
        for (Book b : db) {
            if (b.getId() == book.getId()) {
                b.setTitle(book.getTitle());
                b.setAuthor(book.getAuthor());
                return b;
            }
        }
        throw new IllegalArgumentException("Book not found: id=" + book.getId());
    }

    @Override
    public void deleteById(int id) {
        System.out.println("[DB] deleteById() called");
        db.removeIf(b -> b.getId() == id);
    }
}

