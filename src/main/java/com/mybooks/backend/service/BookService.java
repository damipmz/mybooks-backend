package com.mybooks.backend.service;

import com.mybooks.backend.model.Book;
import com.mybooks.backend.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// # --- LOGICA ---- # //

@Service // Esto le dice a Spring: "Soy una clase de lógica de negocio"
@RequiredArgsConstructor // Lombok crea un constructor con los argumentos 'final' automáticamente
public class BookService {

    private final BookRepository bookRepository; //INYECCION DE DEPENDENCIAS

    // 1. Obtener todos los libros
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // 2. Guardar un libro
    public Book saveBook(Book book) {
        // Aquí podríamos validar cosas antes.
        // Ej: if (book.getTitle() == null) throw new Exception...
        return bookRepository.save(book);
    }

    // 3. Buscar por ID (opcional por ahora)
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }
}