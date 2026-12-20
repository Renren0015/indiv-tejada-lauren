package com.joysistvi.s20.activity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {


    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";


    public static void main(String[] args) {

        //viewAllAlbums();
        //createAlbum("Test Album", 2026, 1);
        //updateAlbum(13, "Updated Album", 2026, 1);
        //deleteAlbum(28);
        //searchAlbums("Updated Album");
        //viewArchivedAlbums();
        //archiveAlbum(13);
        //restoreAlbum(13);


        //viewAllSongs();
        //createSong("Test Song", "Test OPM", "3:33", 1);
        //updateSong(25, "Updated Song", "Updated OPM", "3:33", 1);
        //deleteSong(28);
        //searchSongs("Updated Song");
        //viewArchivedSongs();
        //archivedSong(25);
        //restoreSong(25);

        viewAlbumById(1);
        viewSongById(25);

        viewAllAlbums();
        viewAllSongs();
        viewArchivedAlbums();
        viewArchivedSongs();

    }

    static Connection connect() throws SQLException {

        return DriverManager.getConnection(url, username, password);
    }

    // Albums Here

    static void viewAllAlbums() {

        String query =
                "SELECT albums.id, albums.name, albums.year, artists.name " +
                "FROM artists " +
                "JOIN albums " +
                "ON artists.id = albums.artist_id";

        try (Connection conn = connect();

             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query);

        ) {

            System.out.println("\n--------------- Albums ---------------");
            System.out.printf("%-4s %-20s %-10s %-20s%n", "ID", "Album Name", "Year", "Artist Name");

            while (res.next()) {

                int id = res.getInt("id");
                String name = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("name");

                System.out.printf("%-4d %-20s %-10d %-20s%n", id, name, year, artistName);

            }
        } catch (SQLException e) {
            System.out.println("View All Albums Error: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {

        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();

            PreparedStatement prep = conn.prepareStatement(query);

        ){

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum " + name + " " + year + " added successfully!\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo Album was inserted");
            }

        } catch (SQLException e) {
            System.out.println("Create Albums Error: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {

        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();

            PreparedStatement prep = conn.prepareStatement(query);

        ){

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo Album was updated");
            }

        } catch (SQLException e) {
            System.out.println("Update Albums Error: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {

        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();

            PreparedStatement prep = conn.prepareStatement(query);

        ){

          prep.setInt(1, id);

          int rowsAffected = prep.executeUpdate();

          if (rowsAffected > 0) {
              System.out.println("Album ID " + id + " deleted successfully!");
              viewAllAlbums();
          } else {
              System.out.println("\nNo Album was deleted");
          }

        } catch (SQLException e) {
            System.out.println("Delete Albums Error: " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {

        String query =
                "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery();) {
                System.out.println("\n----- Album Search -----"); // Table Header
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");

                    System.out.printf("%-4d %-20s%n", id, name);
                }

                if (!hasRows) {
                    System.out.println("No matching active albums found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {

        String query =
                "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();

             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query)

        ) {

            System.out.println("\n----- Archive Albums -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");

                System.out.printf("%-4d %-20s%n", id, name);
            }

        } catch (SQLException e) {
            System.out.println("View Archived Albums Error: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbums archived successfully.\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo Albums was archived.");
            }

        } catch (Exception e) {
            System.out.println("Archive Albums Error: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {

        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum restored successfully.\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo Album was restored.");
            }

        } catch (Exception e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }

    // Songs Here

    static void viewAllSongs() {

        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, albums.name AS album, songs.is_archived " +
                "FROM songs " +
                "JOIN albums " +
                "ON songs.album_id = albums.id";

        try (Connection conn = connect();

             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query);

        ) {

            System.out.println("\n--------------- Songs ---------------");
            System.out.printf("%-4s %-30s %-12s %-8s %-20s %-9s%n", "ID", "Title", "Genre", "Length", "Album", "Archived");

            while (res.next()) {

                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");

                String album = res.getString("album");

                byte archivedValue = res.getByte("is_archived");
                String archived = archivedValue == 1 ? "Yes" : "No";

                System.out.printf("%-4s %-30s %-12s %-8s %-20s %-9s%n", id, title, genre, length, album, archived);

            }
        } catch (SQLException e) {
            System.out.println("View All Songs Error: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {

        String query =  "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ){

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong " + title + " " + genre + " " + length + " added successfully!\n");
                viewAllSongs();
            } else {
                System.out.println("\nNo Songs was inserted");
            }

        } catch (SQLException e) {
            System.out.println("Create Songs Error: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {

        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ){

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo Song was updated");
            }

        } catch (SQLException e) {
            System.out.println("Update Songs Error: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {

        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ){

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Song ID " + id + " deleted successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo Song was deleted");
            }

        } catch (SQLException e) {
            System.out.println("Delete Songs Error: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {

        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery();) {
                System.out.println("\n----- Song Search -----"); // Table Header
                System.out.printf("%-4s %-20s%n", "ID", "Title");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String title = res.getString("title");

                    System.out.printf("%-4d %-20s%n", id, title);
                }

                if (!hasRows) {
                    System.out.println("No matching active songs found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {

        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();

             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query)

        ) {

            System.out.println("\n----- Archive Songs -----");
            System.out.printf("%-4s %-20s%n", "ID", "Title");

            while (res.next()) {
                int id = res.getInt("id");
                String title = res.getString("title");

                System.out.printf("%-4d %-20s%n", id, title);
            }

        } catch (SQLException e) {
            System.out.println("View Archived Songs Error: " + e.getMessage());
        }
    }

    static void archivedSong(int id) {

        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSongs archived successfully.\n");
                viewArchivedSongs();
            } else {
                System.out.println("\nNo Songs was archived.");
            }

        } catch (Exception e) {
            System.out.println("Archive Songs Error: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {

        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query);

        ) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong restored successfully.\n");
                viewAllSongs();
            } else {
                System.out.println("\nNo Songs was restored.");
            }

        } catch (Exception e) {
            System.out.println("Restore Songs Error: " + e.getMessage());
        }
    }


    static void viewAlbumById(int id) {

        String query =
                "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.id = ? AND albums.is_archived = 0";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query)

        ) {

            prep.setInt(1, id);

            try (ResultSet res = prep.executeQuery()) {

                System.out.println("\n----- Album ID Search -----");
                System.out.printf("%-4s %-20s %-8s %-20s%n", "ID", "Name", "Year", "Artist");
                boolean hasRows = false;

                while (res.next()) {

                    hasRows = true;

                    int albumId = res.getInt("id");
                    String name = res.getString("name");
                    int year = res.getInt("year");
                    String artist = res.getString("artist_name");

                    System.out.printf("%-4d %-20s %-8d %-20s%n", albumId, name, year, artist);
                }

                if (!hasRows) {
                    System.out.println("No matching active albums found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewSongById(int id) {

        String query =
                "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.id = ?";

        try (Connection conn = connect();

             PreparedStatement prep = conn.prepareStatement(query)

        ) {

            prep.setInt(1, id);

            try (ResultSet res = prep.executeQuery()) {

                System.out.println("\n----- Song Search -----");
                System.out.printf("%-4s %-25s %-12s %-10s %-20s %-9s%n",
                        "ID", "Title", "Genre", "Length", "Album", "Archived");

                boolean hasRows = false;

                while (res.next()) {

                    hasRows = true;

                    int songId = res.getInt("id");
                    String title = res.getString("title");
                    String genre = res.getString("genre");
                    String length = res.getString("length");
                    String album = res.getString("album_name");

                    byte archivedValue = res.getByte("is_archived");
                    String archived = archivedValue == 1 ? "Yes" : "No";

                    System.out.printf("%-4d %-25s %-12s %-10s %-20s %-9s%n",
                            songId, title, genre, length, album, archived);
                }

                if (!hasRows) {
                    System.out.println("No matching songs found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }


}
