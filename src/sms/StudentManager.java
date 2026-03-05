package sms;

import java.util.*;

public class StudentManager {
    private Map<Integer, Student> students = new HashMap<>();
    private StudentDAO dao = new StudentDAO();

    public void addStudent(int rollNumber, String name) {
        if (students.containsKey(rollNumber)) {
            System.out.println("Student already exists");
            return;
        }
        students.put(rollNumber, new Student(rollNumber, name));
        dao.insertStudent(rollNumber, name);
        System.out.println(name + " added successfully");
    }

    public void searchStudent(int rollNumber) {
        Student student = students.get(rollNumber);
        if (student != null) {
            student.displayDetails();
        } else {
            System.out.println("Student not found with roll number: " + rollNumber);
        }
    }

    public void updateGrade(int rollNumber, String course, double grade) {
        Student student = students.get(rollNumber);
        if (student != null) {
            student.addOrUpdateGrade(course, grade);
            dao.insertGrade(rollNumber, course, grade);
        } else {
            System.out.println("Student not found");
        }
    }

    public void removeStudent(int rollNumber) {
        students.remove(rollNumber);
        dao.deleteStudent(rollNumber);
        System.out.println("Student removed");
    }

    public void listAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in memory yet.");
        } else {
            for (Student s : students.values()) {
                s.displayDetails();
                System.out.println("------------");
            }
        }
    }
}
