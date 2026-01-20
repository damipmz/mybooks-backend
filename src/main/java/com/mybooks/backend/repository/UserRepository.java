package com.mybooks.backend.repository;

import com.mybooks.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<Entidad, Tipo_del_ID>
public interface UserRepository extends JpaRepository<User, Long> {

    // ACA PUEDO INVENTAR METODOS PERSONALIZADOS
    // Al escribir "findByUsername", Spring crea automáticamente el SQL para buscar por nombre.
    Optional<User> findByUsername(String username);

    // También podríamos poner: boolean existsByEmail(String email);
}