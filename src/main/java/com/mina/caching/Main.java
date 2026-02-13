package com.mina.caching;

import com.mina.caching.model.Book;
import com.mina.caching.repository.BookRepository;
import com.mina.caching.repository.InMemoryBookRepository;
import com.mina.caching.service.BookService;

public class Main {
    public static void main(String[] args) {
        BookRepository repo = new InMemoryBookRepository();
        BookService service = new BookService(repo);

        service.addBook(new Book(1, "Dune", "Frank Herbert"));
        service.addBook(new Book(2, "1984", "George Orwell"));

        System.out.println("\n--- First getAllBooks() (should query DB) ---");
        System.out.println(service.getAllBooks());

        System.out.println("\n--- Second getAllBooks() (should use CACHE) ---");
        System.out.println(service.getAllBooks());

        System.out.println("\n--- Update book id=2 (invalidate cache) ---");
        service.updateBook(new Book(2, "Nineteen Eighty-Four", "George Orwell"));

        System.out.println("\n--- After update getAllBooks() (should query DB again) ---");
        System.out.println(service.getAllBooks());

        System.out.println("\n--- Manual clear cache ---");
        service.clearCache();

        System.out.println("\n--- After clear getAllBooks() (should query DB again) ---");
        System.out.println(service.getAllBooks());
    }
}
