package com.mybooks.backend.service;

import com.mybooks.backend.model.User;
import com.mybooks.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(User user) {

        // Aquí podrías encriptar la contraseña antes de guardar
        // O verificar si el email ya existe
        return userRepository.save(user);
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}