package com.example.bookstore_mvc.controller;


import com.example.bookstore_mvc.services.BookService;
import com.example.bookstore_mvc.viewmodels.BookViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller // Используем @Controller, а не @RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService authorService) {
        this.bookService = authorService;
    }



    @GetMapping
    @ResponseBody
    public String getAllBooks() {
        List<BookViewModel> authors = bookService.findAll();

        // Динамически генерируем HTML-список
        String booksListHtml = authors.stream()
                .map(book -> String.format("<li><a href='/books/%d'>%s (%s)</a></li>",
                        book.id(), book.title(), book.isbn()))
                .collect(Collectors.joining(""));

        // Возвращаем полную HTML-страницу в виде строки
        return String.format("<html><body><h1>Наши книги</h1><ul>%s</ul></body></html>", booksListHtml);
    }

    @GetMapping("/{id}")
    @ResponseBody
    public String getBookById(@PathVariable Long id) {
        Optional<BookViewModel> authorOpt = bookService.findById(id);

        if (authorOpt.isPresent()) {
            BookViewModel book = authorOpt.get();
            return String.format("<html><body><h1>%s %s</h1><p>ID: %d</p><a href='/books'>Назад к списку</a></body></html>",
                    book.title(), book.isbn(), book.id());
        } else {
            return "<html><body><h1>Книга не найден</h1><a href='/books'>Назад к списку</a></body></html>";
        }
    }


    @GetMapping("/search")
    @ResponseBody
    public String getBooksByTitle(@RequestParam(required = false) String title) {
        if (title == null || title.equals("")) {
            String htmpForm = """
                    <html>
                    <body>
                    <form action='/books/search' method='GET'>
                        <input type='text' name='title'>
                        <button type='submit'>Искать</button>
                    </form>
                    </body>
                    </html>
                    """;

            return htmpForm;
        } else {
            List<BookViewModel> books = bookService.searchByTitle(title);

            if (!books.isEmpty()) {

                // Динамически генерируем HTML-список
                String booksListHtml = books.stream()
                        .map(book -> String.format("<li><a href='/books/%d'>%s (%s)</a></li>",
                                book.id(), book.title(), book.isbn()))
                        .collect(Collectors.joining(""));

                // Возвращаем полную HTML-страницу в виде строки
                return String.format("<html><body><h1>Наши книги</h1><ul>%s</ul></body></html>", booksListHtml);
            } else {
                return "<html><body><h1>Книги не найдены</h1><a href='/books'>Назад к списку</a></body></html>";
            }
        }
    }




}

