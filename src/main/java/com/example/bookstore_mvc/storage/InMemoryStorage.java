package com.example.bookstore_mvc.storage;

import com.example.bookstore_mvc.viewmodels.AuthorViewModel;
import com.example.bookstore_mvc.viewmodels.BookViewModel;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryStorage {
    public final Map<Long, AuthorViewModel> authors = new ConcurrentHashMap<>();
    public final AtomicLong authorSequence = new AtomicLong(0);

    public final Map<Long, BookViewModel> books = new ConcurrentHashMap<>();
    public final AtomicLong bookSequence = new AtomicLong(0);

    public InMemoryStorage() {
        long id1 = authorSequence.incrementAndGet();
        authors.put(id1, new AuthorViewModel(id1, "Лев", "Толстой"));
        long id2 = authorSequence.incrementAndGet();
        authors.put(id2, new AuthorViewModel(id2, "Федор", "Достоевский"));

        long bookId1 = bookSequence.incrementAndGet();
        books.put(bookId1, new BookViewModel(bookId1, "Война и мир", "364294392", authors.get(id1)));

        long bookId2 = bookSequence.incrementAndGet();
        books.put(bookId2, new BookViewModel(bookId2, "Идиот", "90234234", authors.get(id2)));

        long bookId3 = bookSequence.incrementAndGet();
        books.put(bookId3, new BookViewModel(bookId3, "Униженные и оскорбленные", "34502934", authors.get(id2)));
    }
}

