package com.example.bookstore_mvc.controller;

import com.example.bookstore_mvc.services.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MainController {
    BookService bookService;

    public MainController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/")
    @ResponseBody
    public String mainAbout() {
        return String.format("""
            <html>
            <body>
            <h1>Добро пожаловать в наш магазин!!!</h1>
            <h3>У нас аш %s книги!!!</h1>
            </body>
            </html>
        """, bookService.findAll().size()
        );
    }


    @GetMapping("/check")
    @ResponseBody
    public ResponseEntity<String> checkAlive() {
        String result = String.format("""
            <html>
            <body>
            <h1>Я живой</h1>
            </body>
            </html>
        """, bookService.findAll().size()
        );
        return ResponseEntity
                .ok()
                .body(result);
    }
}
