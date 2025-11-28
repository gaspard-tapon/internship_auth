package org.example.repositories;

import org.example.models.User;

public interface UserRepository {
    void add(User user);
    User findByEmail(String email);
    User findById(int id);
}

