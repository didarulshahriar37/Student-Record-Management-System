package org.studentRecordManagement;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args){

        DataStore<Student> storeData = new DataStore<>();

        storeData.add(new Student(230042137, "Didarul Shahriar", 3.4, "Male"));
        storeData.add(new Student(230042100, "Mr. A", 3.5, "Male"));
        storeData.add(new Student(230042162, "Mrs. B", 3.2, "Female"));

        List<Student> students = storeData.getDataList();

        StudentUtils.sort(students);
        System.out.println("Sorted Students according to GPA: ");
        students.forEach(System.out::println);

        Student searched = StudentUtils.search(students, 230042137);
        System.out.println("Searched student: " + searched);

        Map<String, List<Student>> grouped = StudentUtils.group(students);
        System.out.println("Grouped Students by their genders: " + grouped);
    }
}
