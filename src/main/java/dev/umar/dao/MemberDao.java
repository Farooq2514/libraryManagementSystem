package dev.umar.dao;



import dev.umar.model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberDao {

    private Connection connection;

    public MemberDao(Connection connection) {
        this.connection = connection;
    }

    // Add Member
    public void addMember(Member member) {

        String query = "INSERT INTO members(member_name, email, phone) VALUES(?,?,?)";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, member.getMemberName());
            ps.setString(2, member.getEmail());
            ps.setString(3, member.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member Added Successfully.");
            } else {
                System.out.println("Failed To Add Member.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Members
    public void viewMembers() {

        String query = "SELECT * FROM members";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(

                        rs.getInt("member_id") + " | " +
                        rs.getString("member_name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("phone")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Member
    public void updateMember(Member member) {

        String query =
                "UPDATE members SET member_name=?, email=?, phone=? WHERE member_id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, member.getMemberName());
            ps.setString(2, member.getEmail());
            ps.setString(3, member.getPhone());
            ps.setInt(4, member.getMemberId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member Updated Successfully.");
            } else {
                System.out.println("Member Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Member
    public void deleteMember(int id) {

        String query = "DELETE FROM members WHERE member_id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member Deleted Successfully.");
            } else {
                System.out.println("Member Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}