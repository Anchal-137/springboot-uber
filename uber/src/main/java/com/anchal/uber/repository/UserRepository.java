package com.anchal.uber.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.anchal.uber.model.User;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
}
