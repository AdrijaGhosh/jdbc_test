package dao;

import model.Student;
import java.util.List;

public interface StudentDAO {
    void addStudent(Student s) throws Exception;
    List<Student> getAllStudents() throws Exception;
    void updateStudent(Student s) throws Exception;
    void deleteStudent(int id) throws Exception;
}