
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // CREATE: Add a new student
    public void addStudent(String name, int age, String course) {

        String query = "INSERT INTO students (name, age, course) VALUES (?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);

            int rows = ps.executeUpdate();

            System.out.println(rows + " student added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ: Get all students
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("course")
                );

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    // UPDATE: Update student course
    public void updateStudent(int id, String course) {

        String query = "UPDATE students SET course = ? WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setString(1, course);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " student updated!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE: Delete a student
    public void deleteStudent(int id) {

        String query = "DELETE FROM students WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows + " student deleted!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // SEARCH: Find student by ID
    public Student searchStudent(int id) {

        String query = "SELECT * FROM students WHERE id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
