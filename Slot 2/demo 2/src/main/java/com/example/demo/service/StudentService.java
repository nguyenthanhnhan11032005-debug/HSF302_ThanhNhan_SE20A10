package com.example.demo.service;

import com.example.demo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void createStudent(String name, String email, int age) {
        Student s = new Student(name, email, age);
        em.persist(s);

        System.out.println("Saved with ID = " + s.getId());
    }

    @Transactional
    public void printAll() {
        em.createQuery(
                "SELECT s FROM Student s", Student.class).getResultList().forEach(System.out::println);
    }

    @Transactional
    public void updateStudent(Long id, String newName, Integer newAge) {

        Student s = em.find(Student.class, id);

        if (s != null) {
            s.setFullName(newName);
            s.setAge(newAge);

            em.merge(s);

            System.out.println("Updated student ID = " + id);
        } else {
            System.out.println("Student not found!");
        }
    }
    
    @Transactional
    public void deleteStudent(Long id) {

        Student s = em.find(Student.class, id);

        if (s != null) {
            em.remove(s);

            System.out.println("Deleted student ID = " + id);
        } else {
            System.out.println("Student not found!");
        }
    }
}
