package com.app.quizsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Directory: backend/src/main/java/com/app/quizsystem/
 * Defines: QuizSystemApplication — Spring Boot entry point.
 * Executes: Component-scans com.app.quizsystem.* (config, security, controller, service, repository, grading, pdf, client),
 *           initializes HikariDataSource (config/DataSourceConfig.java) and runs Flyway migrations (resources/db/migration/V1..V9).
 */
@SpringBootApplication
public class QuizSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(QuizSystemApplication.class, args);
    }
}
