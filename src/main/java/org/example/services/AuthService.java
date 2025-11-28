package org.example.services;

import org.example.models.Role;
import org.example.models.User;
import org.example.repositories.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    private UserRepository userRepository;

    public AuthService(UserRepository repo) {
        this.userRepository = repo;
    }

    public User login(String email, String password) {
        User u = userRepository.findByEmail(email);
        if (u == null) return null;

        if (!BCrypt.checkpw(password, u.getPasswordHash())) {
            return null;
        }

        return u;
    }

    public User register(String email, String password, Role role) {
        String hash = BCrypt.hashpw(password, BCrypt.gensalt());

        User u = new User(email, hash, role);
        userRepository.add(u);
        return u;
    }
}

