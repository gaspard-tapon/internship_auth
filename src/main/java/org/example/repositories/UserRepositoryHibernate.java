package org.example.repositories;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.example.models.User;

public class UserRepositoryHibernate implements UserRepository {

    private SessionFactory sessionFactory;

    public UserRepositoryHibernate(SessionFactory sf) {
        this.sessionFactory = sf;
    }

    @Override
    public void add(User user) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(user);
            session.getTransaction().commit();
        }
    }

    @Override
    public User findByEmail(String email) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "FROM User WHERE email = :email",
                            User.class
                    )
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }

    @Override
    public User findById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(User.class, id);
        }
    }
}
