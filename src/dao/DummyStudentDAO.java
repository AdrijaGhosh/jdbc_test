package dao;

import model.Student;
import java.util.*;

public class DummyStudentDAO implements StudentDAO {

    public void addStudent(Student s) {
        System.out.println("Dummy add: " + s.getName());
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>();
    }

    public void updateStudent(Student s) {
        System.out.println("Dummy update");
    }

    public void deleteStudent(int id) {
        System.out.println("Dummy delete");
    }
}