package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

public class ClientDemo {

    private static SessionFactory sessionFactory;

    // Build SessionFactory once
    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Movie.class)
                    .buildSessionFactory();
        } catch (Exception e) {
            System.err.println("SessionFactory creation failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ─────────────────────────────────────────────
    // I. INSERT records using a persistent object
    // ─────────────────────────────────────────────
    public static void insertMovies() {
        Session session = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Movie m1 = new Movie("Interstellar",    LocalDate.of(2014, 11, 7),  "Released",  "Sci-Fi",   "Christopher Nolan", 8.7);
            Movie m2 = new Movie("The Dark Knight",  LocalDate.of(2008, 7, 18),  "Released",  "Action",   "Christopher Nolan", 9.0);
            Movie m3 = new Movie("Inception",        LocalDate.of(2010, 7, 16),  "Released",  "Thriller", "Christopher Nolan", 8.8);
            Movie m4 = new Movie("Dune Part Three",  LocalDate.of(2026, 12, 25), "Upcoming",  "Sci-Fi",   "Denis Villeneuve",  0.0);

            // persist() makes each object a persistent entity within the session
            session.persist(m1);
            session.persist(m2);
            session.persist(m3);
            session.persist(m4);

            tx.commit();
            System.out.println("=== INSERT SUCCESSFUL ===");
            System.out.println("Inserted: " + m1);
            System.out.println("Inserted: " + m2);
            System.out.println("Inserted: " + m3);
            System.out.println("Inserted: " + m4);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Insert failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // II. UPDATE Name and Status by ID using HQL with positional parameters (?)
    // ─────────────────────────────────────────────────────────────────────────
    public static void updateMovieNameAndStatus(int movieId, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            // HQL UPDATE with positional parameters  ?1, ?2, ?3
            String hql = "UPDATE Movie SET name = ?1, status = ?2 WHERE id = ?3";

            Query<?> query = session.createQuery(hql);
            query.setParameter(1, newName);
            query.setParameter(2, newStatus);
            query.setParameter(3, movieId);

            int rowsAffected = query.executeUpdate();
            tx.commit();

            System.out.println("\n=== UPDATE SUCCESSFUL ===");
            System.out.println("Rows updated : " + rowsAffected);
            System.out.println("Movie ID     : " + movieId);
            System.out.println("New Name     : " + newName);
            System.out.println("New Status   : " + newStatus);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("Update failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ─────────────────────────────────────
    // Utility: Display all movies via HQL
    // ─────────────────────────────────────
    public static void displayAllMovies() {
        Session session = sessionFactory.openSession();
        try {
            String hql = "FROM Movie ORDER BY id";
            List<Movie> movies = session.createQuery(hql, Movie.class).list();

            System.out.println("\n=== ALL MOVIES IN DATABASE ===");
            if (movies.isEmpty()) {
                System.out.println("No records found.");
            } else {
                movies.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.err.println("Fetch failed: " + e.getMessage());
        } finally {
            session.close();
        }
    }

    // ────────────────────
    // Main – Driver Method
    // ────────────────────
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  Hibernate HQL Demo – Movie Management");
        System.out.println("========================================");

        // I. Insert records
        insertMovies();

        // Display after insert
        displayAllMovies();

        // II. Update Name and Status for Movie with ID = 4
        updateMovieNameAndStatus(4, "Dune: Messiah", "Post-Production");

        // Display after update
        displayAllMovies();

        sessionFactory.close();
    }
}
