package org.example.views;

import java.util.List;
import java.util.Scanner;

public class InternshipView {
    private final Scanner scanner;

    public InternshipView() {
        this.scanner = new Scanner(System.in);
    }

    public int displayMenu() {
        System.out.println("\n==============================");
        System.out.println("        MENU PRINCIPAL        ");
        System.out.println("==============================");
        System.out.println("1. Ajouter un stage (Admin)");
        System.out.println("2. Lister les stages");
        System.out.println("3. Rechercher un stage");
        System.out.println("4. Supprimer un stage (Admin)");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");

        return readInt();
    }

    public void displayList(List<String> lines) {
        System.out.println("\n--- Résultats ---");

        if (lines == null || lines.isEmpty()) {
            System.out.println("Aucun élément à afficher.");
            return;
        }

        for (String line : lines) {
            System.out.println(line);
        }
    }

    public String askForText(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public int readInt() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide :");
            }
        }
    }

    public int askForId(String message) {
        System.out.print(message);
        return readInt();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
