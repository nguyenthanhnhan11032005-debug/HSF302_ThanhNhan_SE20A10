package org.example.gui;

import org.example.configs.AppConfig;
import org.example.pojos.Student;
import org.example.services.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class ManyToOne {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
            StudentService service = context.getBean(StudentService.class);
            Student student = new Student("Nguyen", "Nhan", 99);
            service.save(student);
            context.close();
    }
}
