package dev.umar.dao;
import dev.umar.model.BookIssue;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookIssueDao {

    private Connection connection;

    public BookIssueDao(Connection connection) {
        this.connection = connection;
    }

    // ============================
    // ISSUE BOOK (TRANSACTION)
    // ============================

    public void issueBook(BookIssue issue) {

        try {

            connection.setAutoCommit(false);

            String insertQuery =
                    "INSERT INTO book_issues(member_id, book_id, issue_date, return_date) VALUES(?,?,?,?)";

            PreparedStatement ps1 =
                    connection.prepareStatement(insertQuery);

            ps1.setInt(1, issue.getMemberId());
            ps1.setInt(2, issue.getBookId());
            ps1.setDate(3, issue.getIssueDate());
            ps1.setDate(4, issue.getReturnDate());

            int issueRows = ps1.executeUpdate();

            String updateQuery =
                    "UPDATE books SET available_copies = available_copies - 1 " +
                    "WHERE book_id = ? AND available_copies > 0";

            PreparedStatement ps2 =
                    connection.prepareStatement(updateQuery);

            ps2.setInt(1, issue.getBookId());

            int bookRows = ps2.executeUpdate();

            if (issueRows > 0 && bookRows > 0) {

                connection.commit();

                System.out.println("Book Issued Successfully.");

            } else {

                connection.rollback();

                System.out.println("Issue Failed.");
            }

        } catch (SQLException e) {

            try {

                connection.rollback();

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                connection.setAutoCommit(true);

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // ============================
    // VIEW ISSUED BOOKS (JOIN)
    // ============================

    public void viewIssuedBooks() {

        String query = """
                SELECT
                    bi.issue_id,
                    m.member_name,
                    b.title,
                    bi.issue_date,
                    bi.return_date
                FROM book_issues bi
                JOIN members m
                    ON bi.member_id = m.member_id
                JOIN books b
                    ON bi.book_id = b.book_id
                """;

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                System.out.println(

                        rs.getInt("issue_id") + " | " +
                        rs.getString("member_name") + " | " +
                        rs.getString("title") + " | " +
                        rs.getDate("issue_date") + " | " +
                        rs.getDate("return_date")
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // ============================
    // RETURN BOOK
    // ============================

    public void returnBook(int issueId, int bookId) {

        try {

            connection.setAutoCommit(false);

            String deleteQuery =
                    "DELETE FROM book_issues WHERE issue_id=?";

            PreparedStatement ps1 =
                    connection.prepareStatement(deleteQuery);

            ps1.setInt(1, issueId);

            int deleteRows =
                    ps1.executeUpdate();

            String updateQuery =
                    "UPDATE books SET available_copies = available_copies + 1 WHERE book_id=?";

            PreparedStatement ps2 =
                    connection.prepareStatement(updateQuery);

            ps2.setInt(1, bookId);

            int updateRows =
                    ps2.executeUpdate();

            if (deleteRows > 0 && updateRows > 0) {

                connection.commit();

                System.out.println("Book Returned Successfully.");

            } else {

                connection.rollback();

                System.out.println("Return Failed.");
            }

        } catch (SQLException e) {

            try {

                connection.rollback();

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                connection.setAutoCommit(true);

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }
}