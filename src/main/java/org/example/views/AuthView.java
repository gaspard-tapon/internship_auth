package org.example.views;

import org.example.models.Role;

import java.util.Scanner;

public class AuthView {

    private final Scanner scanner = new Scanner(System.in);

    public int mainMenu() {
        System.out.println("\n===== AUTHENTIFICATION =====");
        System.out.println("1. Connexion");
        System.out.println("2. Inscription");
        System.out.println("0. Quitter");
        System.out.print("> ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String ask(String question) {
        System.out.print(question);
        return scanner.nextLine();
    }

    public Role askRole() {
        System.out.println("Rôle :");
        System.out.println("1. Admin");
        System.out.println("2. Étudiant");
        System.out.print("> ");
        int n = Integer.parseInt(scanner.nextLine());
        return (n == 1) ? Role.ADMIN : Role.STUDENT;
    }

    public void print(String text) {
        System.out.println(text);
    }
}
