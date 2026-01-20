package com.mybooks.backend.controller;

import com.mybooks.backend.model.BookList;
import com.mybooks.backend.service.BookListService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lists")
@RequiredArgsConstructor
public class BookListController {

    private final BookListService bookListService;

    // 1. Crear una lista (POST)
    // Ejemplo: POST /api/lists?userId=1&name=Favoritos
    @PostMapping
    public BookList createList(@RequestParam Long userId, @RequestParam String name) {
        return bookListService.createList(name, userId);
    }

    // 2. Agregar libro a lista (POST)
    // Ejemplo: POST /api/lists/1/books/1 (Lista 1, Libro 1)
    @PostMapping("/{listId}/books/{bookId}")
    public BookList addBookToList(@PathVariable Long listId, @PathVariable Long bookId) {
        return bookListService.addBookToList(listId, bookId);
    }
}