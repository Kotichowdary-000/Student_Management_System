package sms;

import java.util.*;

public class Student {
    private int rollNumber;
    private String name;
    private List<String> courses;
    private Map<String, Double> grades;

    public Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.courses = new ArrayList<>();
        this.grades = new TreeMap<>();
    }

    public int getRollNumber() { return rollNumber; }
    public String getName() { return name; }
    public List<String> getCourses() { return courses; }
    public Map<String, Double> getGrades() { return grades; }

    public void addOrUpdateGrade(String course, double grade) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
        grades.put(course, grade);
        System.out.println("Course & grade updated for " + course);
    }

    public void displayDetails() {
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Name : " + name);
        System.out.println("Courses : " + courses);
        System.out.println("Grades : " + grades);
    }
}
