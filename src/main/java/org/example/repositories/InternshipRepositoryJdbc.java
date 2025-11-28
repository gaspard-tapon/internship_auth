package org.example.repositories;

import java.util.ArrayList;
import java.util.List;

import org.example.models.Internship;
import org.example.utils.Database;

import java.sql.*;

public class InternshipRepositoryJdbc {

    private Database database;

    public InternshipRepositoryJdbc(Database database) {
        this.database = database;
    }

    // ------------------------------
    // ADD (INSERT)
    // ------------------------------
    public void add(Internship internship) {
        String sql = "INSERT INTO internships (title, company, start_date, end_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = this.database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, internship.title());
            ps.setString(2, internship.company());
            ps.setDate(3, Date.valueOf(internship.startDate()));
            ps.setDate(4, Date.valueOf(internship.endDate()));

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ------------------------------
    // READ ALL
    // ------------------------------
    public List<Internship> readAll() {
        List<Internship> list = new ArrayList<>();
        String sql = "SELECT * FROM internships";

        try (Connection conn = this.database.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Internship internship = new Internship(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("company"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate());
                list.add(internship);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ------------------------------
    // READ BY ID
    // ------------------------------
    public Internship readById(int id) {

        String sql = "SELECT * FROM internships WHERE id = ?";

        try (Connection conn = this.database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Internship(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("company"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // not found
    }

    // ------------------------------
    // SEARCH BY TITLE (LIKE)
    // ------------------------------
    public List<Internship> searchByTitle(String keyword) {
        List<Internship> list = new ArrayList<>();

        String sql = "SELECT * FROM internships WHERE title LIKE ?";

        try (Connection conn = this.database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Internship internship = new Internship(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("company"),
                        rs.getDate("start_date").toLocalDate(),
                        rs.getDate("end_date").toLocalDate());
                list.add(internship);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ------------------------------
    // DELETE
    // ------------------------------
    public boolean delete(Internship internship) {
        String sql = "DELETE FROM internships WHERE id = ?";

        try (Connection conn = this.database.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, internship.id());
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
