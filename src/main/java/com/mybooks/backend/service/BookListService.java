package com.mybooks.backend.service;

import com.mybooks.backend.model.Book;
import com.mybooks.backend.model.BookList;
import com.mybooks.backend.model.User;
import com.mybooks.backend.repository.BookListRepository;
import com.mybooks.backend.repository.BookRepository;
import com.mybooks.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class BookListService {

    private final BookListRepository bookListRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    // 1. Crear una lista nueva para un usuario
    public BookList createList(String listName, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        BookList newList = new BookList();
        newList.setName(listName);
        newList.setUser(user);

        return bookListRepository.save(newList);
    }

    // 2. Agregar un libro a una lista existente
    public BookList addBookToList(Long listId, Long bookId) {
        BookList list = bookListRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("Lista no encontrada"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        // Inicializamos la lista si es null para evitar errores
        if (list.getBooks() == null) {
            list.setBooks(new ArrayList<>());
        }

        // Agregamos el libro y guardamos
        list.getBooks().add(book);
        return bookListRepository.save(list);
    }
}