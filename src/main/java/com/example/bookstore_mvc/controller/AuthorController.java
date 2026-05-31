package com.example.bookstore_mvc.controller;

import com.example.bookstore_mvc.services.AuthorService;
import com.example.bookstore_mvc.viewmodels.AuthorViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller // Используем @Controller, а не @RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    @ResponseBody
    public String getAllAuthors() {
        List<AuthorViewModel> authors = authorService.findAll();

        // Динамически генерируем HTML-список
        String authorsListHtml = authors.stream()
                .map(author -> String.format("<li><a href='/authors/%d'>%s %s</a></li>",
                        author.id(), author.firstName(), author.lastName()))
                .collect(Collectors.joining(""));

        // Возвращаем полную HTML-страницу в виде строки
        return String.format("<html><body><h1>Наши авторы</h1><ul>%s</ul></body></html>", authorsListHtml);
    }

    @GetMapping("/{id}")
    @ResponseBody
    public String getAuthorById(@PathVariable Long id) {
        Optional<AuthorViewModel> authorOpt = authorService.findById(id);

        if (authorOpt.isPresent()) {
            AuthorViewModel author = authorOpt.get();
            return String.format("<html><body><h1>%s %s</h1><p>ID: %d</p><a href='/authors'>Назад к списку</a></body></html>",
                    author.firstName(), author.lastName(), author.id());
        } else {
            return "<html><body><h1>Автор не найден</h1><a href='/authors'>Назад к списку</a></body></html>";
        }
    }
}
