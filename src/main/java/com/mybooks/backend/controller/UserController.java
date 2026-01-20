package com.mybooks.backend.controller;

import java.util.List;
import com.mybooks.backend.model.User;
import com.mybooks.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users") // La ruta será /api/users
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //1- Registrar un usuario nuevo (POST)
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    //2- Buscar usuario por username (GET)
    // Ejemplo de uso: http://localhost:8080/api/users/damian
    @GetMapping("/{username}")
    public User getUserByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }

    //** TEMPORARIO: Obetener todos los usuarios (GET)
    // URL: http://localhost:8080/api/users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}