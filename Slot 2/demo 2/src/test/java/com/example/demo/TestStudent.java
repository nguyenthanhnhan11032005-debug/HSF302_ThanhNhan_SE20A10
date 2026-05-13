package com.example.demo;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TestStudent {
    @Autowired
    private StudentService studentService;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    @Transactional
    public void testCreateStudent() {
        Student student = entityManager.find(Student.class, 1L);
        assertNotNull(student);
        assertEquals("Nguyen Thanh Nhan", student.getFullName());
        assertEquals(21, student.getAge());
    }

    @Test
    @Transactional
    public void testUpdateStudent() {
        studentService.updateStudent(1L, "Nguyen Thanh Nhan Updated", 22);

        Student student = entityManager.find(Student.class, 1L);

        assertNotNull(student);
        assertEquals("Nguyen Thanh Nhan Updated", student.getFullName());
        assertEquals(22, student.getAge());
    }

    @Test
    @Transactional
    public void testDeleteStudent(){
        studentService.deleteStudent(1L);
        Student student = entityManager.find(Student.class, 1L);
        assertNull(student);
    }
}
