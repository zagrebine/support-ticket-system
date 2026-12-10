package org.example.dao;

import org.example.model.User;

public interface UserRepository {
    boolean save(User user);
    User findByEmail(String email);
    boolean existsByEmail(String email);
    User findById(Long id);
}