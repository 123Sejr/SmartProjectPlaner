package ek.dk.smartprojectplaner.repository;
//Ansvarlig: Amanda
import ek.dk.smartprojectplaner.model.SubProject;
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
class SubProjectRepoTest {

    @Autowired
    private SubProjectRepo repo;

    //Tester at alle delprojekterne fra et bestemt projekt kan hentes
    @Test
    void shouldGetAllSubProjectsByProjectId() {
        List<SubProject> getAll = repo.getAllSubProjectsByProjectId(2);

        assertThat(getAll).isNotNull();
        assertThat(getAll.size()).isEqualTo(2);
        assertThat(getAll.get(0).getName()).isEqualTo("Conforming/Online");
        assertThat(getAll.get(1).getName()).isEqualTo("Color grading");
    }

    //Tester at et nyt delprojekt, tilknyttet et bestemt projekt, kan oprettes og hentes.
    @Test
    void shouldCreateSubProject() {
        SubProject newSubProject = new SubProject(6, "SoMe", "Dette er en beskrivelse af håndteringen af SoMe", LocalDate.of(2027,2,1), LocalDate.of(2027,2,7), 2);
        repo.createSubProject(newSubProject, newSubProject.getProjectId());

        List<SubProject> getAll = repo.getAllSubProjectsByProjectId(2);

        assertThat(getAll).isNotNull();
        assertThat(getAll.size()).isEqualTo(3);
        assertThat(getAll.get(0).getName()).isEqualTo("Conforming/Online");
        assertThat(getAll.get(1).getName()).isEqualTo("Color grading");
        assertThat(getAll.get(2).getName()).isEqualTo("SoMe");

    }
}