package dev.umar.menu;



import dev.umar.dao.BookDao;
import dev.umar.model.Book;

import java.sql.Connection;
import java.util.Scanner;

public class BookMenu {

    private Scanner scanner;
    private BookDao bookDao;

    public BookMenu(Connection connection) {
        scanner = new Scanner(System.in);
        bookDao = new BookDao(connection);
    }

    public void start() {

        while (true) {

            System.out.println("\n========== BOOK MENU ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("0. Back");
            System.out.print("Enter Choice : ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    Book book = new Book();

                    System.out.print("Title : ");
                    book.setTitle(scanner.nextLine());

                    System.out.print("Author : ");
                    book.setAuthor(scanner.nextLine());

                    System.out.print("Category : ");
                    book.setCategory(scanner.nextLine());

                    System.out.print("Available Copies : ");
                    book.setAvailableCopies(scanner.nextInt());

                    bookDao.addBook(book);

                    break;

                case 2:

                    bookDao.viewBooks();

                    break;

                case 3:

                    Book updateBook = new Book();

                    System.out.print("Book ID : ");
                    updateBook.setBookId(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Title : ");
                    updateBook.setTitle(scanner.nextLine());

                    System.out.print("Author : ");
                    updateBook.setAuthor(scanner.nextLine());

                    System.out.print("Category : ");
                    updateBook.setCategory(scanner.nextLine());

                    System.out.print("Available Copies : ");
                    updateBook.setAvailableCopies(scanner.nextInt());

                    bookDao.updateBook(updateBook);

                    break;

                case 4:

                    System.out.print("Book ID : ");
                    int id = scanner.nextInt();

                    bookDao.deleteBook(id);

                    break;

                case 0:

                    return;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}