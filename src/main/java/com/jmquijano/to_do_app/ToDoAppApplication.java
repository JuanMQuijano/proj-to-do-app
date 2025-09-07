package com.jmquijano.to_do_app;

import com.jmquijano.to_do_app.domain.entity.Task;
import com.jmquijano.to_do_app.infrastructure.repository.TaskRepositoryJpa;
import com.jmquijano.to_do_app.infrastructure.repository.jpa.TaskJpa;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@AllArgsConstructor
public class ToDoAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(ToDoAppApplication.class, args);
    }

    private final TaskRepositoryJpa taskRepositoryJpa;

    @Bean
    CommandLineRunner init() {
        return args -> {

            List<TaskJpa> taskList = List.of(
                    new TaskJpa(null, "Task Number One", "Description One", Boolean.FALSE, null, null),
                    new TaskJpa(null, "Task Number Two", "Description Two", Boolean.FALSE, null, null),
                    new TaskJpa(null, "Task Number Three", "Description Three", Boolean.TRUE, null, null),
                    new TaskJpa(null, "Task Number Four", "Description Four", Boolean.FALSE, null, null),
                    new TaskJpa(null, "Task Number Five", "Description Five", Boolean.FALSE, null, null)
            );

            taskRepositoryJpa.saveAll(taskList);
        };
    }

}
