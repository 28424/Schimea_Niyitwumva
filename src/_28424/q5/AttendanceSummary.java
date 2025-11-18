package _28424.q5;
import java.time.LocalDate;

public final class AttendanceSummary extends LeaveRequest {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, LocalDate createdDate, LocalDate updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             LocalDate sessionDate, String topic,
                             String recordStudentID, String sessionID, String status,
                             LocalDate requestDate, String reason, boolean approved,
                             LocalDate reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, recordStudentID, sessionID, status, requestDate, reason, approved);
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public String generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        double attendancePercentage = totalSessions > 0 ? (totalPresent * 100.0) / totalSessions : 0;

        System.out.println("\n28424 - ATTENDANCE SUMMARY");
        System.out.println("=".repeat(50));
        System.out.println("Institution: 28424-" + getInstitutionName());
        System.out.println("Department: 28424-" + getDepartmentName());
        System.out.println("Course: 28424-" + getCourseName() + " (" + getCourseCode() + ")");
        System.out.println("Instructor: 28424-" + getInstructorName());
        System.out.println("Student: 28424-" + getStudentName());
        System.out.println("Student ID: 28424-" + getStudentID());
        System.out.println("Total Sessions: 28424-" + totalSessions);
        System.out.println("Present: 28424-" + totalPresent);
        System.out.println("Absent: 28424-" + totalAbsent);
        System.out.println("Attendance %: 28424-" + String.format("%.2f", attendancePercentage) + "%");
        System.out.println("Report Date: 28424-" + reportDate);
        System.out.println("=".repeat(50));
        return null;
    }
}