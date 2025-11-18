package _28424.q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== 28424 - ATTENDANCE SUMMARY INPUT SYSTEM ===\n");

        System.out.print("Enter ID (>0): ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Institution Name: ");
        String institutionName = sc.nextLine();

        System.out.print("Institution Code (>=3 chars): ");
        String code = sc.nextLine();

        System.out.print("Institution Address: ");
        String address = sc.nextLine();

        System.out.print("Department Name: ");
        String departmentName = sc.nextLine();

        System.out.print("Department Head: ");
        String departmentHead = sc.nextLine();

        System.out.print("Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Course Code: ");
        String courseCode = sc.nextLine();

        System.out.print("Course Credits (>0): ");
        int credits = sc.nextInt();
        sc.nextLine();

        System.out.print("Instructor Name: ");
        String instructorName = sc.nextLine();

        System.out.print("Instructor Email: ");
        String email = sc.nextLine();

        System.out.print("Instructor Phone (10 digits): ");
        String phone = sc.nextLine();

        System.out.print("Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Student ID: ");
        String studentID = sc.nextLine();

        System.out.print("Student Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Session Topic: ");
        String topic = sc.nextLine();

        System.out.print("Session Date (YYYY-MM-DD): ");
        LocalDate sessionDate = LocalDate.parse(sc.nextLine());

        System.out.print("Attendance Student ID: ");
        String recordStudentID = sc.nextLine();

        System.out.print("Session ID: ");
        String sessionID = sc.nextLine();

        System.out.print("Attendance Status (Present/Absent): ");
        String status = sc.nextLine();

        System.out.print("Leave Request Reason: ");
        String reason = sc.nextLine();

        System.out.print("Leave Request Date (YYYY-MM-DD): ");
        LocalDate requestDate = LocalDate.parse(sc.nextLine());

        System.out.print("Approved? (true/false): ");
        boolean approved = sc.nextBoolean();

        System.out.print("Total Present: ");
        int totalPresent = sc.nextInt();

        System.out.print("Total Absent: ");
        int totalAbsent = sc.nextInt();
        sc.nextLine();

        AttendanceSummary summary = new AttendanceSummary(
                id, LocalDate.now(), LocalDate.now(),
                institutionName, code, address,
                departmentName, departmentHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic,
                recordStudentID, sessionID, status,
                requestDate, reason, approved,
                LocalDate.now(),
                totalPresent, totalAbsent
        );

        // ==== INPUT SUMMARY ====
        System.out.println("\n" + "=".repeat(50));
        System.out.println("INPUT SUMMARY");
        System.out.println("=".repeat(50));

        System.out.println("\n[Entity]");
        System.out.printf("ID: %d\n", id);

        System.out.println("\n[Institution]");
        System.out.printf("Name: %s\n", institutionName);
        System.out.printf("Code: %s\n", code);
        System.out.printf("Address: %s\n", address);

        System.out.println("\n[Department]");
        System.out.printf("Name: %s\n", departmentName);
        System.out.printf("Head: %s\n", departmentHead);

        System.out.println("\n[Course]");
        System.out.printf("Name: %s\n", courseName);
        System.out.printf("Code: %s\n", courseCode);
        System.out.printf("Credits: %d\n", credits);

        System.out.println("\n[Instructor]");
        System.out.printf("Name: %s\n", instructorName);
        System.out.printf("Email: %s\n", email);
        System.out.printf("Phone: %s\n", phone);

        System.out.println("\n[Student]");
        System.out.printf("Name: %s\n", studentName);
        System.out.printf("ID: %s\n", studentID);
        System.out.printf("Age: %d\n", age);

        System.out.println("\n[Class Session]");
        System.out.printf("Date: %s\n", sessionDate);
        System.out.printf("Topic: %s\n", topic);

        System.out.println("\n[Attendance Record]");
        System.out.printf("Student ID: %s\n", recordStudentID);
        System.out.printf("Session ID: %s\n", sessionID);
        System.out.printf("Status: %s\n", status);

        System.out.println("\n[Leave Request]");
        System.out.printf("Reason: %s\n", reason);
        System.out.printf("Request Date: %s\n", requestDate);
        System.out.printf("Approved: %b\n", approved);

        System.out.println("\n[Attendance Summary]");
        System.out.printf("Total Present: %d\n", totalPresent);
        System.out.printf("Total Absent: %d\n", totalAbsent);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("GENERATING SUMMARY...");
        System.out.println("=".repeat(50));

        // Business logic
        String result = summary.generateSummary();
        System.out.println("\n=== ATTENDANCE SUMMARY OUTPUT ===");
        System.out.println("28424:" + result);

        sc.close();

        System.out.println("\n>>> END OF EXECUTION [StudentID:28424] <<<");
    }
}
