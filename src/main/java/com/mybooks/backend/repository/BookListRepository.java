package com.mybooks.backend.repository;

import com.mybooks.backend.model.BookList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookListRepository extends JpaRepository<BookList, Long> {
    // Aquí sí podría ser útil buscar listas por usuario más adelante
}