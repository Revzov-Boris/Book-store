package com.example.bookstore_mvc.services;

import com.example.bookstore_mvc.storage.InMemoryStorage;
import com.example.bookstore_mvc.viewmodels.AuthorViewModel;
import com.example.bookstore_mvc.viewmodels.BookViewModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final InMemoryStorage storage;

    public BookService(InMemoryStorage storage) {
        this.storage = storage;
    }

    public List<BookViewModel> findAll() {
        return storage.books.values().stream().toList();
    }

    public Optional<BookViewModel> findById(Long id) {
        return Optional.ofNullable(storage.books.get(id));
    }

    public List<BookViewModel> searchByTitle(String title) {
        title = title.toLowerCase();
        List<BookViewModel> searchBooks = new ArrayList<>();
        for (BookViewModel book : findAll()) {
            if (book.title().toLowerCase().contains(title)) {
                searchBooks.add(book);
            }
        }
        return searchBooks;
    }
}
