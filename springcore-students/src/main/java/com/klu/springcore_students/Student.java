package com.klu.springcore_students;

public class Student {

    private int id;
    private String name;
    private int year;

    private Course course;
    private String email;
    private String phoneNumber;

    // Constructor Injection
    public Student(int id, String name, int year) {
        this.id = id;
        this.name = name;
        this.year = year;
    }

    // Setter Injection
    public void setCourse(Course course) {
        this.course = course;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Student Details\n" +
               "-----------------\n" +
               "ID: " + id +
               "\nName: " + name +
               "\nYear: " + year +
               "\nEmail: " + email +
               "\nPhone: " + phoneNumber +
               "\nCourse: " + course;
    }
}