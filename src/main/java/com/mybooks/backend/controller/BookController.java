package com.mybooks.backend.controller;

import com.mybooks.backend.model.Book;
import com.mybooks.backend.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Indica que esta clase maneja peticiones REST y devuelve JSON
@RequestMapping("/api/books") // La dirección base será: http://localhost:8080/api/books
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // GET: Para obtener datos
    // Ruta final: GET http://localhost:8080/api/books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // POST: Para enviar/guardar datos
    // Ruta final: POST http://localhost:8080/api/books
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        // @RequestBody le dice a Spring: "Toma el JSON que viene en la petición y convertilo a un objeto Book"
        return bookService.saveBook(book);
    }
}