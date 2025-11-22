package questionTwo;

import java.util.Scanner;

public class Main {
    
    private static final String STUDENT_ID = "27281";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("=== Enter School Details ===");
            System.out.print("School name: "); String schoolName = sc.nextLine();
            System.out.print("Address: "); String address = sc.nextLine();
            System.out.print("Phone (10 digits): "); String phone = sc.nextLine();
            System.out.print("Email: "); String email = sc.nextLine();

            System.out.println("=== Department ===");
            System.out.print("Department name: "); String deptName = sc.nextLine();
            System.out.print("Department code (≥3 chars): "); String deptCode = sc.nextLine();

            System.out.println("=== Teacher ===");
            System.out.print("Teacher name: "); String teacherName = sc.nextLine();
            System.out.print("Subject: "); String subject = sc.nextLine();
            System.out.print("Teacher email: "); String teacherEmail = sc.nextLine();
            System.out.print("Teacher phone (10 digits): "); String teacherPhone = sc.nextLine();

            System.out.println("=== Student ===");
            System.out.print("Student name: "); String studentName = sc.nextLine();
            System.out.print("Roll number (>0): "); int roll = Integer.parseInt(sc.nextLine());
            System.out.print("Grade: "); String grade = sc.nextLine();
            System.out.print("Contact number: "); String contact = sc.nextLine();

            System.out.println("=== Course ===");
            System.out.print("Course name: "); String courseName = sc.nextLine();
            System.out.print("Course code: "); String courseCode = sc.nextLine();
            System.out.print("Credit hours (>0): "); int creditHours = Integer.parseInt(sc.nextLine());

            System.out.println("=== Exam & Result ===");
            System.out.print("Exam name: "); String examName = sc.nextLine();
            System.out.print("Max marks (>0): "); int maxMarks = Integer.parseInt(sc.nextLine());
            System.out.print("Exam date: "); String examDate = sc.nextLine();
            System.out.print("Obtained marks (>=0): "); double obtained = Double.parseDouble(sc.nextLine());
            System.out.print("Remarks: "); String remarks = sc.nextLine();

            System.out.println("=== Fees ===");
            System.out.print("Tuition fee (>0): "); double tuition = Double.parseDouble(sc.nextLine());
            System.out.print("Exam fee (>0): "); double examFee = Double.parseDouble(sc.nextLine());

            StudentRecord record = new StudentRecord(
                    1, "2025-01-01", "2025-01-02",
                    schoolName, address, phone, email,
                    deptName, deptCode,
                    teacherName, subject, teacherEmail, teacherPhone,
                    studentName, roll, grade, contact,
                    courseName, courseCode, creditHours,
                    examName, maxMarks, examDate,
                    obtained, remarks,
                    tuition, examFee
            );

            double average = record.calculateAverageMarks();
            double totalFee = record.getTotalFee();

            System.out.println("\n--- Student Record Summary ---");
            System.out.println("Student: " + record.getStudentName());
            System.out.println("Roll: " + record.getRollNumber());
            System.out.println("Grade: " + record.getGrade());
            System.out.println(String.format("Average Marks: %.2f%%", average));
            System.out.println(String.format("Total Fee: %.2f", totalFee) + " " + STUDENT_ID);

        } catch (DataException de) {
            System.out.println("Validation error: " + de.getMessage() + " " + "stu123456");
        } catch (NumberFormatException nfe) {
            System.out.println("Invalid number input. " + "stu123456");
        } finally {
            sc.close();
        }
    }
}
