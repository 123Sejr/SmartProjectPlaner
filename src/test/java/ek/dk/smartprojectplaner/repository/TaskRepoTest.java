package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Sql(scripts = "classpath:h2init.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class TaskRepoTest {

    @Autowired
    private TaskRepo repo;

    @Test
    void getAllTasksOfSubProject() {
        List<Task> tasks = getAllTasksOfSubProject();
    }

    @Test
    void createTask() {

        Task task = new Task();
        System.out.println(task.getId());
        task.setName("Klip scene 17");

        assertThat(Objects.equals(task.getName(), "Klip scene 17"));


    }
}