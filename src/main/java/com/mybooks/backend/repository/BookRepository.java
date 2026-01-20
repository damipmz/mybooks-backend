package com.mybooks.backend.repository;

import com.mybooks.backend.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    // Por ahora no necesitamos métodos especiales, con los básicos alcanza.
}