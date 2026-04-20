import java.sql.*;

public class StudentDAO {

    // ADD
    public void addStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name, email, marks) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.name);
            ps.setString(2, s.email);
            ps.setInt(3, s.marks);

            ps.executeUpdate();
            System.out.println("Student Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW
    public void getStudents() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("email") + " " +
                    rs.getInt("marks")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE
    public void updateStudent(int id, int marks) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET marks=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, marks);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Updated!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE
    public void deleteStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Deleted!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}