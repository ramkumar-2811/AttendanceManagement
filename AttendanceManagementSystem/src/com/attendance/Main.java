package com.attendance;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        AttendanceDAO attendanceDAO = new AttendanceDAO();

        while (true) {

            System.out.println("\nAttendance Management System");
            System.out.println("1 Add Student");
            System.out.println("2 Mark Attendance");
            System.out.println("3 View Attendance");
            System.out.println("4 Calculate Percentage");
            System.out.println("5 Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Department: ");
                    String dept = sc.next();

                    Student student = new Student(name, dept);

                    studentDAO.addStudent(student);

                    break;

                case 2:

                    System.out.print("Student ID: ");
                    int id = sc.nextInt();

                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.next();

                    System.out.print("Status (Present/Absent): ");
                    String status = sc.next();

                    Attendance attendance =
                            new Attendance(id, date, status);

                    attendanceDAO.markAttendance(attendance);

                    break;

                case 3:

                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();

                    attendanceDAO.viewAttendance(sid);

                    break;

                case 4:

                    System.out.print("Student ID: ");
                    int pid = sc.nextInt();

                    attendanceDAO.calculatePercentage(pid);

                    break;

                case 5:

                    System.exit(0);
            }
        }
    }
}