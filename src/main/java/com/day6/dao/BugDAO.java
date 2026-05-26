package com.day6.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.day6.models.Bug;
import com.day6.util.DBUtil;

public class BugDAO {

    public void insertBug(Bug bug) {

        String sql = "INSERT INTO bugs(title,severity,assigned_to,status) VALUES(?,?,?,?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getSeverity());
            ps.setString(3, bug.getAssignedTo());
            ps.setString(4, "OPEN");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug inserted into DB");
            } else {
                System.out.println("❌ Bug insert failed");
            }

        } catch (Exception e) {
            System.out.println("Error inserting bug");
            e.printStackTrace();
        }
    }

    public void getAllBugs() {

        String sql = "SELECT * FROM bugs ORDER BY id";

        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("severity") + " | " +
                        rs.getString("assigned_to") + " | " +
                        rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No bugs found");
            }

        } catch (Exception e) {
            System.out.println("Error fetching bugs");
            e.printStackTrace();
        }
    }

    public void updateStatus(int id, String status) {

        // optional safety check
        if (!status.equalsIgnoreCase("OPEN") &&
            !status.equalsIgnoreCase("IN_PROGRESS") &&
            !status.equalsIgnoreCase("RESOLVED")) {

            System.out.println("❌ Invalid status value");
            return;
        }

        String sql = "UPDATE bugs SET status=? WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.toUpperCase());
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Status updated");
            } else {
                System.out.println("❌ Bug ID not found");
            }

        } catch (Exception e) {
            System.out.println("Error updating status");
            e.printStackTrace();
        }
    }

    public void deleteBug(int id) {

        String sql = "DELETE FROM bugs WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
                 ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted");
            } else {
                System.out.println("❌ Bug ID not found");
            }

        } catch (Exception e) {
            System.out.println("Error deleting bug");
            e.printStackTrace();
        }
    }
}