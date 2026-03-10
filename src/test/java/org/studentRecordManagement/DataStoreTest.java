package org.studentRecordManagement;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DataStoreTest {
    @Test
    void shouldStoreAndRetrieveStudents() {

        DataStore<Student> store = new DataStore<>();

        Student s1 = new Student(230042137, "Didarul Shahriar", 3.4, "Male");
        Student s2 = new Student(230042162, "Mrs. B", 3.2, "Female");

        store.add(s1);
        store.add(s2);

        List<Student> students = store.getDataList();

        assertEquals(2, students.size());
        assertEquals("Didarul Shahriar", students.get(0).getName());
        assertEquals("Mrs. B", students.get(1).getName());
    }
}