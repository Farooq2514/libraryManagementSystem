package dev.umar.dao;



import dev.umar.model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookDao {

    private Connection connection;

    public BookDao(Connection connection) {
        this.connection = connection;
    }

    // Add Book
    public void addBook(Book book) {

        String query = "INSERT INTO books(title, author, category, available_copies) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getAvailableCopies());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Added Successfully.");
            } else {
                System.out.println("Failed To Add Book.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Books
    public void viewBooks() {

        String query = "SELECT * FROM books";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(

                        rs.getInt("book_id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("author") + " | " +
                        rs.getString("category") + " | " +
                        rs.getInt("available_copies")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Book
    public void updateBook(Book book) {

        String query =
                "UPDATE books SET title=?, author=?, category=?, available_copies=? WHERE book_id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getAvailableCopies());
            ps.setInt(5, book.getBookId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Updated Successfully.");
            } else {
                System.out.println("Book Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Book
    public void deleteBook(int id) {

        String query = "DELETE FROM books WHERE book_id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Deleted Successfully.");
            } else {
                System.out.println("Book Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}