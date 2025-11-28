package org.example.repositories;

import org.example.models.Internship;
import org.hibernate.*;

import java.util.List;

public class InternshipRepositoryHibernate {

    private SessionFactory sessionFactory;

    public InternshipRepositoryHibernate(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void add(Internship internship) {
        try (Session s = sessionFactory.openSession()) {
            s.beginTransaction();
            s.persist(internship);
            s.getTransaction().commit();
        }
    }

    public List<Internship> readAll() {
        try (Session s = sessionFactory.openSession()) {
            return s.createQuery("FROM Internship", Internship.class).getResultList();
        }
    }

    public Internship readById(int id) {
        try (Session s = sessionFactory.openSession()) {
            return s.find(Internship.class, id);
        }
    }

    public List<Internship> searchByTitle(String keyword) {
        try (Session s = sessionFactory.openSession()) {
            return s.createQuery("FROM Internship i WHERE i.title LIKE :kw", Internship.class)
                    .setParameter("kw", "%" + keyword + "%")
                    .getResultList();
        }
    }

    public boolean delete(int id) {
        try (Session s = sessionFactory.openSession()) {
            s.beginTransaction();
            Internship i = s.find(Internship.class, id);
            if (i == null) {
                s.getTransaction().commit();
                return false;
            }
            s.remove(i);
            s.getTransaction().commit();
            return true;
        }
    }
}
