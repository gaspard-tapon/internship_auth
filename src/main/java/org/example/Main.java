package org.example;

import org.example.controllers.AuthController;
import org.example.controllers.InternshipController;

import org.example.models.Role;
import org.example.models.User;

import org.example.repositories.*;
import org.example.repositories.UserRepository;

import org.example.services.AuthService;
import org.example.services.AuthContext;
import org.example.services.InternshipService;

import org.example.utils.HibernateUtil;
import org.example.views.AuthView;
import org.example.views.InternshipView;

import org.hibernate.SessionFactory;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        SessionFactory sf = HibernateUtil.getSessionFactory();

        // ===== REPOS =====
        InternshipRepositoryHibernate internshipRepo = new InternshipRepositoryHibernate(sf);
        UserRepository userRepo = new UserRepositoryHibernate(sf);

        // ===== SERVICES =====
        AuthService authService = new AuthService(userRepo);
        InternshipService internshipService = new InternshipService(internshipRepo);

        // ===== VIEWS =====
        AuthView authView = new AuthView();
        InternshipView internshipView = new InternshipView();

        // ===== CONTROLLERS =====
        AuthController authController =
                new AuthController(authService, authView);
        InternshipController internshipController =
                new InternshipController(internshipService, internshipView);

        // ===== AUTH =====
        User loggedUser = authController.start();

        if (loggedUser == null) {
            System.out.println("Au revoir !");
            HibernateUtil.shutdown();
            return;
        }

        System.out.println("\nBienvenue "
                + loggedUser.getEmail()
                + " (" + loggedUser.getRole() + ")");

        // ===== MENUS =====
       internshipController.start();

        HibernateUtil.shutdown();
    }


}
