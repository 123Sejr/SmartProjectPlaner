package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.time.LocalDate;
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
    void shouldGetAllTasksOfSubProject() {
        List<Task> tasks = repo.getAllTasksOfSubProject(2);

        assertThat(tasks.getFirst().getName().equals("1. gennemklip"));
    }


    @Test
    void shouldCreateTask() {

        Task task = new Task();
        task.setName("Klip scene 17");
        task.setStartDate(LocalDate.of(2025,7,1));
        task.setEndDate(LocalDate.of(2026,1,12));

        // Test fejler, hvis task bliver oprettet uden dato. Det bør fikses. Dato bør ikke være obligatorisk.

        repo.createTask(task, 2);

        List<Task> tasks = repo.getAllTasksOfSubProject(2);

        assertThat(Objects.equals(task.getName(), "Klip scene 17"));
        assertThat(tasks.get(1).getName().equals("Klip scene 17"));


    }

    @Test
    void shouldEditTask() {
        Task task = repo.getTaskFromId(2);

        // tjekker startværdi
        assertThat(task.getDescription().equals("Højt tempo"));

        task.setDescription("wee");

        repo.editTask(task);

        List<Task> tasks = repo.getAllTasksOfSubProject(2);

        // tjekker værdi efter ændring
        assertThat(Objects.equals(task.getDescription(), "wee"));
        assertThat(tasks.get(1).getDescription().equals("wee"));
    }

//    @Test
//    void shouldDeleteTask() {
//        Task task = repo.getTaskFromId(1);
//
//        repo.deleteTask(task);
//
//        List<Task> getAll = repo.getAllTasksOfSubProject(2);
//
//        assertThat(getAll).isNotNull();
//        assertThat(getAll.size()).isEqualTo(1);
//    }

    @Test
    void shouldGetAssignee() {
        List<Person> allAssignee = repo.getAssignee(1);

        assertThat(allAssignee).isNotNull();
        assertThat(allAssignee.get(0).getName()).isEqualTo("Dan");
    }
}