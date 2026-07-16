package dev.umar.menu;



import dev.umar.dao.BookIssueDao;
import dev.umar.model.BookIssue;

import java.sql.Connection;
import java.sql.Date;
import java.util.Scanner;

public class BookIssueMenu {

    private Scanner scanner;
    private BookIssueDao bookIssueDao;

    public BookIssueMenu(Connection connection) {
        scanner = new Scanner(System.in);
        bookIssueDao = new BookIssueDao(connection);
    }

    public void start() {

        while (true) {

            System.out.println("\n========== BOOK ISSUE MENU ==========");
            System.out.println("1. Issue Book");
            System.out.println("2. View Issued Books");
            System.out.println("3. Return Book");
            System.out.println("0. Back");
            System.out.print("Enter Choice : ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    BookIssue issue = new BookIssue();

                    System.out.print("Member ID : ");
                    issue.setMemberId(scanner.nextInt());

                    System.out.print("Book ID : ");
                    issue.setBookId(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Issue Date (yyyy-MM-dd) : ");
                    issue.setIssueDate(Date.valueOf(scanner.nextLine()));

                    System.out.print("Return Date (yyyy-MM-dd) : ");
                    issue.setReturnDate(Date.valueOf(scanner.nextLine()));

                    bookIssueDao.issueBook(issue);

                    break;

                case 2:

                    bookIssueDao.viewIssuedBooks();

                    break;

                case 3:

                    System.out.print("Issue ID : ");
                    int issueId = scanner.nextInt();

                    System.out.print("Book ID : ");
                    int bookId = scanner.nextInt();

                    bookIssueDao.returnBook(issueId, bookId);

                    break;

                case 0:

                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}