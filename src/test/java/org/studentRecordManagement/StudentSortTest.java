package org.studentRecordManagement;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentSortTest {
    @Test
    void shouldSortStudentsByGPA() {

        List<Student> students = new ArrayList<>();

        students.add(new Student(230042137,"Didarul Shahriar",3.5,"Male"));
        students.add(new Student(230042100,"Mr. A",3.9,"Male"));
        students.add(new Student(230042162,"Mrs. C",3.2,"Female"));

        StudentUtils.sort(students);

        assertEquals(3.2, students.get(0).getGpa());
        assertEquals(3.5, students.get(1).getGpa());
        assertEquals(3.9, students.get(2).getGpa());
    }
}