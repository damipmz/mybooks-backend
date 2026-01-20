package com.mybooks.backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data; // getters y setters
import java.util.List;

@Entity
@Data // Utilizo data importado de lombook para los getters y setters automaticos
@Table(name = "users") // "User" es una palabra reservada en Postgres, mejor llamamos a la tabla "users"
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    private String email;
    private String password;

    // Un usuario puede tener muchas listas personalizadas
    // "mappedBy" se refiere al nombre del atributo en la clase BookList
    // CascadeType.ALL significa que si borras al usuario, se borran sus listas
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<BookList> bookLists; //lista para guardar objetis de tipo booklis (listas creadas)

}