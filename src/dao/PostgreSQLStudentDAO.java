package dao;

import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostgreSQLStudentDAO implements StudentDAO {

    public void addStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO student VALUES (?,?,?,?,?)");
        ps.setInt(1, s.getId());
        ps.setString(2, s.getName());
        ps.setString(3, s.getEmail());
        ps.setInt(4, s.getAge());
        ps.setString(5, s.getMobile());
        ps.executeUpdate();
        con.close();
    }

    public List<Student> getAllStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM student");

        List<Student> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new Student(
                rs.getInt(1),
                rs.getString(2),
                rs.getString(3),
                rs.getInt(4),
                rs.getString(5)
            ));
        }
        con.close();
        return list;
    }

    public void updateStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement(
                "UPDATE student SET name=?, email=?, age=?, mobile=? WHERE id=?");
        ps.setString(1, s.getName());
        ps.setString(2, s.getEmail());
        ps.setInt(3, s.getAge());
        ps.setString(4, s.getMobile());
        ps.setInt(5, s.getId());
        ps.executeUpdate();
        con.close();
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("DELETE FROM student WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}