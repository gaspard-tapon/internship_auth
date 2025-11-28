package org.example.controllers;

import org.example.models.Internship;
import org.example.models.Role;
import org.example.services.AuthContext;
import org.example.services.InternshipService;
import org.example.views.InternshipView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


public class InternshipController {

    private InternshipService internshipService;
    private InternshipView consoleView;

    public InternshipController(InternshipService internshipService, InternshipView consoleView) {
        this.internshipService = internshipService;
        this.consoleView = consoleView;
    }

    public void start() {
        int choice;

        do {
            choice = consoleView.displayMenu();

            switch (choice) {

                case 1 -> addInternship();
                case 2 -> listInternship();
                case 3 -> searchInternship();
                case 4 -> deleteInternship();
                case 0 -> consoleView.displayMessage("Au revoir !");
                default -> consoleView.displayMessage("Choix invalide.");
            }

        } while (choice != 0);
    }

    public void addInternship() {

        if (AuthContext.getUser().getRole() != Role.ADMIN) {
            consoleView.displayMessage("Vous n’avez pas les droits pour ajouter un stage.");
            return;
        }

        String title = consoleView.askForText("Titre : ");
        String company = consoleView.askForText("Entreprise : ");
        String startDateString = consoleView.askForText("Date de début (dd-MM-yyyy) : ");
        String endDateString = consoleView.askForText("Date de fin (dd-MM-yyyy) : ");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate startDateFormat = LocalDate.parse(startDateString, formatter);
        LocalDate endDateFormat = LocalDate.parse(endDateString, formatter);

        internshipService.add(title, company, startDateFormat, endDateFormat);
        consoleView.displayMessage("Stage ajouté avec succès !");
    }

    public void listInternship() {
        List<Internship> stages = internshipService.readAll();

        List<String> lines = stages.stream()
                .map(s -> "(" + s.id() + ")[" + s.company() + "] " + s.title() + " - " + s.startDate().toString()
                        + " => " + s.endDate().toString())
                .toList();

        consoleView.displayList(lines);
    }

    public void searchInternship() {
        String keyword = consoleView.askForText("Mot-clé : ");

        List<Internship> stages = internshipService.search(keyword);

        List<String> lines = stages.stream()
                .map(s -> s.id() + " | " + s.company() + " - " + s.title())
                .toList();

        consoleView.displayList(lines);
    }

    public void deleteInternship() {
        if (AuthContext.getUser().getRole() != Role.ADMIN) {
            consoleView.displayMessage("Vous n'avez pas les droits pour supprimer un stage.");
            return;
        }
        try {
            int id = consoleView.askForId("ID du stage à supprimer : ");
            internshipService.delete(id);
            consoleView.displayMessage("Stage supprimé avec succès !");
        } catch (Exception e) {
            consoleView.displayMessage("Aucun stage trouvé avec cet ID.");
        }
    }
}