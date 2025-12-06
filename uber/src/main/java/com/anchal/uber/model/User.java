package com.anchal.uber.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String username;
    private String password; // stored BCrypt hashed
    private String role; // ROLE_USER or ROLE_DRIVER

    // constructors, getters, setters
    // (use Lombok @Data/@NoArgsConstructor/@AllArgsConstructor if available)
}
