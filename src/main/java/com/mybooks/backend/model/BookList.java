package com.mybooks.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class BookList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // Ej: "Favoritos Sci-Fi", "Por leer 2026"

    // N a 1 (Muchas listas pertenecen a un usuario)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // N a N (Una lista tiene muchos libros, un libro puede estar en muchas listas)
    @ManyToMany

    // TABLA INTERMEDIA que creará Postgres
    @JoinTable(
            name = "list_books_intermediate",
            joinColumns = @JoinColumn(name = "list_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private List<Book> books;
}