package org.example.repositories;


import org.example.models.Internship;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InternshipRepositoryInMemory {
    private final List<Internship> internships = new ArrayList<>();
    private int nextId = 0;


    public InternshipRepositoryInMemory(int size) {
        for (int i = 0; i < size; i++) {
            Internship internship = new Internship(nextId, "Title_" + i, "Company_" + i, LocalDate.of(2000 + i, 10, 19),
                    LocalDate.of(2000 + i, 10, 28));
            internships.add(internship);
            nextId++;
        }
    }

    public List<Internship> readAll() {
        return this.internships;
    }

    public Internship readById(int id) throws Exception {
        for (Internship internship : internships) {
            if (internship.id() == id) {
                return internship;
            }
        }
        throw new Exception("Aucun stage avec cet id : " + id);
    }

    public void add(Internship internship) {
        internship.setId(nextId);
        this.internships.add(internship);
        nextId++;
    }

    public List<Internship> searchByTitle(String keyword) {
        return this.internships.stream()
                .filter(internship -> internship.title()
                        .toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    public boolean delete(Internship internship) {
        return this.internships.remove(internship);
    }
}