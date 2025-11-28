package org.example.services;

import org.example.models.Internship;
import org.example.repositories.*;

import java.time.LocalDate;
import java.util.List;


public class InternshipService {
    private InternshipRepositoryHibernate internshipRepositoryHibernate;

    public InternshipService(InternshipRepositoryHibernate internshipRepositoryHibernate) {
        this.internshipRepositoryHibernate = internshipRepositoryHibernate;
    }

    public void add(String title, String company, LocalDate startDate, LocalDate endDate) {
        Internship newInternship = new Internship(title, company, startDate, endDate);
        internshipRepositoryHibernate.add(newInternship);
    }

    public List<Internship> readAll() {
        return internshipRepositoryHibernate.readAll();
    }

    public List<Internship> search(String keyword) {
        return internshipRepositoryHibernate.searchByTitle(keyword);
    }

    public void delete(int id) throws Exception {
        try {
            Internship internship = internshipRepositoryHibernate.readById(id);
            internshipRepositoryHibernate.delete(internship.id());
        } catch (Exception e) {
            throw new Exception("Erreur lors de la suppression");
        }

    }
}
