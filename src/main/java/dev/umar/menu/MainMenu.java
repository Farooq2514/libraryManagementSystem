package dev.umar.menu;



import dev.umar.dao.BookIssueDao;

import java.sql.Connection;
import java.util.Scanner;

public class MainMenu {

    private Scanner scanner;

    private Connection connection;

    public MainMenu(Connection connection) {

        this.connection = connection;

        scanner = new Scanner(System.in);
    }

    public void start() {

        while (true) {

            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Book Operations");
            System.out.println("2. Member Operations");
            System.out.println("3. Book Issue Operations");
            System.out.println("4. View Issued Books");
            System.out.println("0. Exit");
            System.out.print("Enter Choice : ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    BookMenu bookMenu = new BookMenu(connection);

                    bookMenu.start();

                    break;

                case 2:

                    MemberMenu memberMenu = new MemberMenu(connection);

                    memberMenu.start();

                    break;

                case 3:

                    BookIssueMenu issueMenu = new BookIssueMenu(connection);

                    issueMenu.start();

                    break;

                case 4:

                    BookIssueDao issueDao = new BookIssueDao(connection);

                    issueDao.viewIssuedBooks();

                    break;

                case 0:

                    System.out.println("Thank You!");

                    return;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}