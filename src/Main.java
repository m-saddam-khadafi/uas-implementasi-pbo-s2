import javax.swing.SwingUtilities;
import java.sql.*;

public class Main {
    public static void main(String[] args) {
//        Student student1 = new Student(
//                101,
//                "Alice",
//                "alice@ex.com"
//        );
//
//        Student student2 = new Student(
//                102,
//                "Bob",
//                "bob@ex.com"
//        );

//        System.out.println("Student 1's name : " + student1.name);
//        System.out.println("Student 2's name : " + student2.name);
//
//        String studentName = student1.getName();
//        System.out.println("Student 1's name : " + studentName);
//        student1.setEmail("alice@school.com");
//        Student undergrad = new Student(110, "Alice", "alice@sch.com");
//        GraduateStudent graduateStudent = new GraduateStudent(
//                202,
//                "Bob",
//                "bob@sch.com",
//                "Quantum Computing"
//        );

//        System.out.println("Grad student name " + graduateStudent.getName());
//        System.out.println("Grad student thesis " + graduateStudent.getThesisTopic());

//        Student[] studentlist = new Student[3];
//        studentlist[0] = new Student(101, "Alice", "Alice@sch.com");
//        studentlist[1] = new GraduateStudent(202, "Bob", "bob@sch.com", "Quantum Computing");
//        studentlist[2] = new Student(103, "Charlie", "charlie@sch.com");

//        System.out.println("\n--- University Roster ---");
//        for (Student s : studentlist) {
//            s.displayInfo();
//
//            System.out.println();
//        }
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
//        try (Connection conn = DatabaseConnector.getConnection();
//             Statement stmt = conn.createStatement();
//             ResultSet rs = stmt.executeQuery("SELECT 1")) {
//            if (rs.next()) {
//                System.out.println("Successfully connected and ran a test query!");
//                System.out.println("Database returned: " + rs.getInt(1));
//            }
//        } catch (SQLException e) {
//            System.err.println("Database connection error: " + e.getMessage());
//        }
    }
}