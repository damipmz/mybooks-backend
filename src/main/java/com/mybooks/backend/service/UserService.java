package com.mybooks.backend.service;

import com.mybooks.backend.model.User;
import com.mybooks.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(User user) {
        // 1- Verifico si ya existe el nombre de usuario
        if (userRepository.existsByUsername(user.getUsername())){
            throw new RuntimeException("El nombre de ingresado usuario ya existe.");
        }

        // 2- Verifico si ya existe el mail de usuario
        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("El email ingresado ya existe.");
        }
        return userRepository.save(user); //Guardo si paso validaciones

        // Aquí podría encriptar la contraseña antes de guardar

    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}