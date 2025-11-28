package org.example.services;

import org.example.models.Role;
import org.example.models.User;

public class Middleware {

    public static void requireRole(Role role) {
        User u = AuthContext.getUser();

        if (u == null) {
            throw new RuntimeException("Non connecté");
        }

        if (u.getRole() != role) {
            throw new RuntimeException("Accès refusé : rôle insuffisant");
        }
    }
}
