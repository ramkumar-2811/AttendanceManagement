package com.attendance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AttendanceDAO {

    public void markAttendance(Attendance attendance) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO attendance(student_id, date, status) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, attendance.getStudentId());
            ps.setString(2, attendance.getDate());
            ps.setString(3, attendance.getStatus());

            ps.executeUpdate();

            System.out.println("Attendance marked");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewAttendance(int studentId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM attendance WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getDate("date") + "  " +
                        rs.getString("status"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void calculatePercentage(int studentId) {

        try {

            Connection con = DBConnection.getConnection();

            String totalQuery =
                    "SELECT COUNT(*) FROM attendance WHERE student_id=?";

            PreparedStatement ps1 = con.prepareStatement(totalQuery);

            ps1.setInt(1, studentId);

            ResultSet rs1 = ps1.executeQuery();

            rs1.next();

            int total = rs1.getInt(1);

            String presentQuery =
                    "SELECT COUNT(*) FROM attendance WHERE student_id=? AND status='Present'";

            PreparedStatement ps2 = con.prepareStatement(presentQuery);

            ps2.setInt(1, studentId);

            ResultSet rs2 = ps2.executeQuery();

            rs2.next();

            int present = rs2.getInt(1);

            double percentage = (present * 100.0) / total;

            System.out.println("Attendance Percentage = " + percentage + "%");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}