package org.studentRecordManagement;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentSearchTest {
    @Test
    void shouldFindStudentById() {

        List<Student> students = new ArrayList<>();

        students.add(new Student(1,"A",3.5,"Male"));
        students.add(new Student(2,"B",3.9,"Female"));

        Student result = StudentUtils.search(students, 2);

        assertNotNull(result);
        assertEquals("B", result.getName());
    }

}