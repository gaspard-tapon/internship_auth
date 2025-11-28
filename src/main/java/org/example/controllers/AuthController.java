package org.example.controllers;

import org.example.models.Role;
import org.example.models.User;
import org.example.services.AuthService;
import org.example.services.AuthContext;
import org.example.views.AuthView;

public class AuthController {

    private AuthService authService;
    private AuthView view;

    public AuthController(AuthService authService, AuthView view) {
        this.authService = authService;
        this.view = view;
    }

    public User start() {
        while (true) {
            int choice = view.mainMenu();

            switch (choice) {
                case 1 -> { return login(); }
                case 2 -> { return register(); }
                case 0 -> { return null; }
                default -> view.print("Choix invalide.");
            }
        }
    }

    public User login() {
        String email = view.ask("Email : ");
        String password = view.ask("Mot de passe : ");

        User u = authService.login(email, password);


        if (u == null) {
            view.print("Identifiants incorrects !");
            return null;
        }

        AuthContext.setUser(u);

        view.print("Connexion réussie !");
        return u;
    }

    public User register() {
        String email = view.ask("Email : ");
        String password = view.ask("Mot de passe : ");

        Role role = view.askRole();

        User u = authService.register(email, password, role);
        AuthContext.setUser(u);

        view.print("Utilisateur créé !");
        return u;
    }
}
