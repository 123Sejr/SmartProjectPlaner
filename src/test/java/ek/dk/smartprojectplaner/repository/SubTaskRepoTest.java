package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.SubTask;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.context.jdbc.Sql.ExecutionPhase.BEFORE_TEST_METHOD;

@SpringBootTest
@ActiveProfiles("test")
@Sql(scripts = "classpath:h2init.sql", executionPhase = BEFORE_TEST_METHOD)

class SubTaskRepoTest {

    @Autowired
    private SubTaskRepo repo;

    //Tester at alle delopgaver fra en bestemt opgave kan hentes
    @Test
    void shouldGetAllSubTasksByTaskId() {
        List<SubTask> getAll = repo.getAllSubTasksByTaskId(1);

        assertThat(getAll).isNotNull();
        assertThat(getAll.size()).isEqualTo(1);
        assertThat(getAll.get(0).getName()).isEqualTo("Delopgave til første gennemklip");
        assertThat(getAll.get(0).getStartDate()).isEqualTo(LocalDate.of(2027,2,9));
    }

    //Tester at en ny delopgave, tilknyttet en bestemt opgave, kan oprettes og hentes.
    @Test
    void shouldCreateSubTask() {
        SubTask newSubtask = new SubTask(2, "Delopgave nr.2", "Dybdegående beskrivelse", LocalDate.of(2027,4,10), LocalDate.of(2027,10,10), 1);
        repo.createSubTask(newSubtask, 1);

        List<SubTask> getAll = repo.getAllSubTasksByTaskId(1);

        assertThat(getAll).isNotNull();
        assertThat(getAll.size()).isEqualTo(2);
        assertThat(getAll.get(0).getName()).isEqualTo("Delopgave til første gennemklip");
        assertThat(getAll.get(0).getStartDate()).isEqualTo(LocalDate.of(2027,2,9));
        assertThat(getAll.get(1).getName()).isEqualTo("Delopgave nr.2");
        assertThat(getAll.get(1).getStartDate()).isEqualTo(LocalDate.of(2027,4,10));
    }

    @Test
    void shouldGetAssignee() {
        List<Person> allAssignee = repo.getAssignee(1);

        assertThat(allAssignee).isNotNull();
        assertThat(allAssignee.get(0).getName()).isEqualTo("Dan");
    }
}