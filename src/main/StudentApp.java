package main;

import dao.*;
import model.Student;
import Exception.InvalidStudentDataException;

import java.util.*;

public class StudentApp {

    static void validate(Student s) throws InvalidStudentDataException {
        if (s.getName().isEmpty() || s.getName().matches("\\d+"))
            throw new InvalidStudentDataException("Invalid name");

        if (!s.getEmail().contains("@"))
            throw new InvalidStudentDataException("Invalid email");

        if (s.getAge() <= 0)
            throw new InvalidStudentDataException("Invalid age");

        if (!s.getMobile().matches("\\d{10}"))
            throw new InvalidStudentDataException("Invalid mobile number");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new PostgreSQLStudentDAO(); // poly

        while (true) {
            System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Exit");
            int ch = sc.nextInt();

            try {
                if (ch == 1) {
                    System.out.println("Enter id, name, email, age, mobile");
                    Student s = new Student(
                        sc.nextInt(),
                        sc.next(),
                        sc.next(),
                        sc.nextInt(),
                        sc.next()
                    );
                    validate(s);
                    dao.addStudent(s);
                    System.out.println("Student added");
                }
                else if (ch == 2) {
                    dao.getAllStudents().forEach(
                        st -> System.out.println(st.getId()+" "+st.getName())
                    );
                }
                else if (ch == 3) {
                    System.out.println("Enter id, name, email, age, mobile");
                    Student s = new Student(
                        sc.nextInt(),
                        sc.next(),
                        sc.next(),
                        sc.nextInt(),
                        sc.next()
                    );
                    validate(s);
                    dao.updateStudent(s);
                    System.out.println("Updated");
                }
                else if (ch == 4) {
                    System.out.println("Enter id");
                    dao.deleteStudent(sc.nextInt());
                    System.out.println("Deleted");
                }
                else {
                    break;
                }
            }
            catch (InvalidStudentDataException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}