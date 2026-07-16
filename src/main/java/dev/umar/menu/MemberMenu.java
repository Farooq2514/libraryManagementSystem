package dev.umar.menu;



import dev.umar.dao.MemberDao;
import dev.umar.model.Member;

import java.sql.Connection;
import java.util.Scanner;

public class MemberMenu {

    private Scanner scanner;
    private MemberDao memberDao;

    public MemberMenu(Connection connection) {
        scanner = new Scanner(System.in);
        memberDao = new MemberDao(connection);
    }

    public void start() {

        while (true) {

            System.out.println("\n========== MEMBER MENU ==========");
            System.out.println("1. Add Member");
            System.out.println("2. View Members");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("0. Back");
            System.out.print("Enter Choice : ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    Member member = new Member();

                    System.out.print("Member Name : ");
                    member.setMemberName(scanner.nextLine());

                    System.out.print("Email : ");
                    member.setEmail(scanner.nextLine());

                    System.out.print("Phone : ");
                    member.setPhone(scanner.nextLine());

                    memberDao.addMember(member);

                    break;

                case 2:

                    memberDao.viewMembers();

                    break;

                case 3:

                    Member updateMember = new Member();

                    System.out.print("Member ID : ");
                    updateMember.setMemberId(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Member Name : ");
                    updateMember.setMemberName(scanner.nextLine());

                    System.out.print("Email : ");
                    updateMember.setEmail(scanner.nextLine());

                    System.out.print("Phone : ");
                    updateMember.setPhone(scanner.nextLine());

                    memberDao.updateMember(updateMember);

                    break;

                case 4:

                    System.out.print("Member ID : ");
                    int id = scanner.nextInt();

                    memberDao.deleteMember(id);

                    break;

                case 0:

                    return;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}