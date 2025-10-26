import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (student_id, name, email) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, student.getStudentId());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getEmail());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DatabaseConnector.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String name  = rs.getString("name");
                String email = rs.getString("email");
                students.add(new Student(id, name, email));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public void updateStudent(Student student) {
        String sql = "UPDATE students SET name = ?, email = ? WHERE student_id = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setInt(3, student.getStudentId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean swapStudentEmails(int studentIdA, int studentIdB) {
        String getEmailSql = "SELECT email FROM students WHERE student_id = ?";
        String updateEmailSql = "UPDATE students SET email = ? WHERE student_id = ?";
        Connection conn = null;

        try {
            conn = DatabaseConnector.getConnection();
            // 1. Disable auto-commit to start the transaction
            conn.setAutoCommit(false);

            // Prepare statements
            PreparedStatement getStmt = conn.prepareStatement(getEmailSql);
            PreparedStatement updateStmt = conn.prepareStatement(updateEmailSql);
            getStmt.setInt(1, studentIdA);
            ResultSet rsA = getStmt.executeQuery();
            String emailA = rsA.next() ? rsA.getString("email") : null;

            getStmt.setInt(1, studentIdB);
            ResultSet rsB = getStmt.executeQuery();
            String emailB = rsB.next() ? rsB.getString("email") : null;

            if (emailA == null || emailB == null) {
                throw new SQLException("One or both students not found.");
            }

// 3. Perform the updates
            updateStmt.setString(1, emailB);
            updateStmt.setInt(2, studentIdA);
            updateStmt.executeUpdate();

            updateStmt.setString(1, emailA);
            updateStmt.setInt(2, studentIdB);
            updateStmt.executeUpdate();

// 4. If all successful, commit the transaction
            conn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("Transaction is being rolled back.");
            if (conn != null) {
                try {
                    conn.rollback(); // 5. If any error, rollback
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.close(); // 6. Always close the connection
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
}
}