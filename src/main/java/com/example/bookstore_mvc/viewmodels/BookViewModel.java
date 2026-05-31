package com.example.bookstore_mvc.viewmodels;

public record BookViewModel(
        Long id,
        String title,
        String isbn,
        AuthorViewModel author
) {
}
