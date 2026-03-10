package org.studentRecordManagement;

public class Student {
    private int studentID;
    private String name;
    private double gpa;
    private String gender;

    public Student(int studentID, String name, double gpa, String gender) {
        this.studentID = studentID;
        this.name = name;
        this.gpa = gpa;
        this.gender = gender;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public String getGender() {
        return gender;
    }

    public String toString(){
        return studentID + " | " +  name + " | " + gpa + " | " + gender;
    }
}
