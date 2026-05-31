package com.example.bookstore_mvc.services;

import com.example.bookstore_mvc.storage.InMemoryStorage;
import com.example.bookstore_mvc.viewmodels.AuthorViewModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {
    private final InMemoryStorage storage;

    public AuthorService(InMemoryStorage storage) {
        this.storage = storage;
    }

    public List<AuthorViewModel> findAll() {
        return storage.authors.values().stream().toList();
    }

    public Optional<AuthorViewModel> findById(Long id) {
        return Optional.ofNullable(storage.authors.get(id));
    }
}

