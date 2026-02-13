package com.mina.caching.service;

import com.mina.caching.cache.Cache;
import com.mina.caching.cache.InMemoryCache;
import com.mina.caching.model.Book;
import com.mina.caching.repository.BookRepository;

import java.util.List;

public class BookService {

    private static final String ALL_BOOKS_KEY = "books:all";

    private final BookRepository repo;
    private final Cache<String, List<Book>> cache;

    public BookService(BookRepository repo) {
        this.repo = repo;
        this.cache = InMemoryCache.getInstance();
    }

    public List<Book> getAllBooks() {
        if (cache.contains(ALL_BOOKS_KEY)) {
            System.out.println("[CACHE] hit");
            return cache.get(ALL_BOOKS_KEY);
        }

        System.out.println("[CACHE] miss");
        List<Book> books = repo.findAll();

        List<Book> cachedCopy = List.copyOf(books);

        cache.put(ALL_BOOKS_KEY, cachedCopy);
        return cachedCopy;
    }


    public Book addBook(Book book) {
        Book saved = repo.save(book);
        cache.invalidate(ALL_BOOKS_KEY);
        return saved;
    }

    public Book updateBook(Book book) {
        Book updated = repo.update(book);
        cache.invalidate(ALL_BOOKS_KEY);
        return updated;
    }

    public void deleteBook(int id) {
        repo.deleteById(id);
        cache.invalidate(ALL_BOOKS_KEY);
    }

    public void clearCache() {
        cache.clear();
    }
}
