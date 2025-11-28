package org.example.services;

import org.example.models.User;

public class AuthContext {

    private static User currentUser;

    public static void setUser(User user) {
        currentUser = user;
    }

    public static User getUser() {
        return currentUser;
    }

    public static void logout() {
        currentUser = null;
    }

    public static boolean isLogged() {
        return currentUser != null;
    }
}
