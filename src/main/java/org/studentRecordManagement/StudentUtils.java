package org.studentRecordManagement;

import java.util.*;

public class StudentUtils {

    //Task: Sort the Student Records according to GPA
    public static void sort(List<Student> students){
        Collections.sort(students, Comparator.comparingDouble(Student::getGpa));
    }

    //Task: Search the Student Records for a particular student
    public static Student search(List<Student> students, int studentID){
        for(Student student : students){
            if(student.getStudentID() == studentID){
                return student;
            }
        }

        return null;
    }

    //Task: Group the students into two lists by their gender. The function returns a Map object that map the gender to the corresponding list of persons
    public static Map<String, List<Student>> group(List<Student> students){
        Map<String, List<Student>> result = new HashMap<>();

        for(Student student : students){
            String gender = student.getGender();

            result.putIfAbsent(gender, new ArrayList<>());
            result.get(gender).add(student);
        }

        return result;
    }
}
