package com.joysistvi.s20.discussion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        //viewArtists();
        //createArtist("Eminem");
        //updateArtist(7, "Eminem");
        //deleteArtist("Eminem");
        //archiveArtist(8);
        //restoreArchiveArtist(8);
        //searchArtist("Jason");
        viewAllAlbums();

    }

    // Ducking Exception
    static Connection connect() throws SQLException {

        return DriverManager.getConnection(url, username, password);

    }

    static void viewArchivedArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 0";

        // Try-with resources automatically closes Connection,
        // Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL
             ResultSet res = stmnt.executeQuery(query) // Execute query and store the returned rows to resultset
        ) {

            System.out.println("\n----- Artists -----"); // Table Header
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            // res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s%n", id, name);
            }

        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void viewArtists() {
        String query = "SELECT * FROM artists";

        // Try-with resources automatically closes Connection,
        // Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL
             ResultSet res = stmnt.executeQuery(query) // Execute query and store the returned rows to resultset
        ) {

            System.out.println("\n----- Artists -----"); // Table Header
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            // res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s%n", id, name);
            }

        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ){
            prep.setString(1, name);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtists " + name + " added successfully!\n");
                // RAW (Read after Write);
                viewArtists();
            } else {
                System.out.println("\nNo Artists was inserted");
            }

        } catch (Exception e) {
            System.out.println("Create Artists Error: " + e.getMessage());
        }
    }

    // Updates the name of an artist based on the supplied ID.
    static void updateArtist(int id, String name) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
            PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, name);
            prep.setInt(2, id);

            int  rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtists " + name + " updated successfully!\n");
                viewArtists();
            } else {
                System.out.println("\nNo Artists was updated");
            }

        } catch (Exception e) {
            System.out.println("Update Artists Error: " + e.getMessage());
        }
    }

    static void deleteArtist(int id) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
            PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtists " + id + " deleted successfully!\n");
                viewArtists();
            } else {
                System.out.println("\nNo Artists was deleted. Name not found.");
            }

        } catch (Exception e) {
            System.out.println("Delete Artists Error: " + e.getMessage());
        }
    }

    static void archiveArtist(int id) {
        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, String.valueOf(id));

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtists archived successfully.\n");
                viewArchivedArtists();
            } else {
                System.out.println("\nNo Artists was archived.");
            }

        } catch (Exception e) {
            System.out.println("Delete Artists Error: " + e.getMessage());
        }
    }

    static void restoreArchiveArtist(int id) {
        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtists archived successfully.\n");
                viewArchivedArtists();
            } else {
                System.out.println("\nNo Artists was archived.");
            }

        } catch (Exception e) {
            System.out.println("Delete Artists Error: " + e.getMessage());
        }
    }

    static void searchArtist(String artistNameKeyword) {

        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
        ) {
            prep.setString(1, "%" + artistNameKeyword + "%");

            try (ResultSet res = prep.executeQuery();) {
                System.out.println("\n----- Artist Search Result -----"); // Table Header
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");

                    System.out.printf("%-4d %-20s%n", id, name);
                }

                if (!hasRows) {
                    System.out.println("No matching active artists found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
        }
    }


    // [SECTION] ALBUMS CRUD
    static void viewAllAlbums() {

        String query = "SELECT albums.id, albums.name, albums.year, artists.name " +
                "FROM artists " +
                "JOIN albums " +
                "ON artists.id = albums.artist_id";

        // Try-with resources automatically closes Connection, Statement and ResultSet
        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
             ResultSet res = stmnt.executeQuery(query); // Execute query and store the returned rows to resultset
        ) {
            System.out.println("\n----- Albums -----"); // Table Header
            System.out.printf("%-4s %-20s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            //  res.next() moves the cursor row-by-row; return false when no more rows remain
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("name");
                // Print each row aligned with the header widths above.
                System.out.printf("%-4d %-20s %-10d %-20s%n", id, name, year, artistName);
            }
        } catch (SQLException e) {
            System.out.println("Read Albums: " + e.getMessage());
        }
    }

    // Soft Delete / Archive
    // Mini-Activity
    // updateArtist()
    // deleteArtists()


    /*

        - DDL (Data Definition Language): CREATE DATABASE, CREATE TABLE, ALTER TABLE, DROP TABLE
        - DML (Data Manipulation Language): INSERT, UPDATE, DELETE (adds, modified, or removes data).
            Typically, uses PreparedStatement (specifically with '?' parameters to prevent SQL injection)
            and executeUpdate(). Which returns the number of affected rows (int)
        - DQL (Data Query Language): SELECT (reads/fetches data from the database).
            Uses executeQuery, which returns a ResultSet.
            Typically, uses Statement when there are no parameters.
            NOTE: Even for SELECT queries, we still use PreparedStatement
            whenever there are '?' filters (e.g., WHERE name LIKE ? or WHERE id = ?).

     */




}
