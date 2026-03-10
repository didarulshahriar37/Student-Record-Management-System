package org.studentRecordManagement;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class StudentGroupTest {
    @Test
    void shouldGroupStudentsByGender() {

        List<Student> students = new ArrayList<>();

        students.add(new Student(1,"A",3.5,"Male"));
        students.add(new Student(2,"B",3.9,"Male"));
        students.add(new Student(3,"C",3.7,"Female"));

        Map<String,List<Student>> result =
                StudentUtils.group(students);

        assertEquals(2, result.get("Male").size());
        assertEquals(1, result.get("Female").size());
    }
}