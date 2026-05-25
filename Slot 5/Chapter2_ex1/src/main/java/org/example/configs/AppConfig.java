package org.example.configs;

import org.example.aspects.LoggingAspect;
import org.example.services.StudentService;
import org.example.services.StudentServiceImpl;
import org.springframework.context.annotation.Bean;

public class AppConfig {
    @Bean
    public StudentService myService() {
        return new StudentServiceImpl();
    }

    @Bean
    public LoggingAspect loggingAspect() {
        return new LoggingAspect();
    }
}
