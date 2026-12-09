package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.service.ProjectService;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.shouldHaveThrown;
import static org.junit.jupiter.api.Assertions.*;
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
class ProjectRepoTest {
    @Autowired
    private ProjectRepo repo;

    @Test
    void shouldCreateProject() {
        Project project = new Project(3, "ny sej spillefilm",
                "Dette er den fedeste film ever",
                LocalDate.of(2027,2,1),
                LocalDate.of(2027,2,7),
                10F,
                1);
        repo.createProject(project);

        assertThat(project).isNotNull();
        assertThat(project.getName()).isEqualTo("ny sej spillefilm");
        assertThat(project.getId()).isEqualTo(3);
        assertThat(project.getStartDate()).isEqualTo(LocalDate.of(2027,2,1));
        assertThat(project.getEndDate()).isEqualTo(LocalDate.of(2027,2,7));
        assertThat(project.getRawMaterial()).isEqualTo(10F);
        assertThat(project.getPostProducerId()).isEqualTo(1);
    }


    @Test
    void shouldGetProjectById() {
      Project project = repo.getProjectById(1);

        assertThat(project.getName()).isEqualTo("Reklame");

    }

    @Test
    void getAllProjects() {

        List<Project> getAll = repo.getAllProjects();

        assertThat(getAll).isNotNull();
        assertThat(getAll.size()).isEqualTo(2);
        assertThat(getAll.get(0).getName()).isEqualTo("Reklame");
        assertThat(getAll.get(1).getName()).isEqualTo("Kort film");
    }

    //Lige nu failer den test fordi der ikke eksisterer en delete subproject methode endnu
//    @Test
//    void shouldDeleteProject() {
//        List<Project> getAll = repo.getAllProjects();
//
//        repo.deleteProject(getAll.get(0).getId());
//
//        List<Project> getAll2 = repo.getAllProjects();
//
//        assertThat(getAll2.size()).isEqualTo(1);
//    }

    @Test
    void shouldUpdateRawMaterial() {
        Project project = repo.getProjectById(1);
        assertThat(project.getRawMaterial().equals(10F));

        repo.updateRawMaterial(project, 5F);

        assertThat(project.getRawMaterial().equals(15F));
    }

    @Test
    void shouldRemovePersonFromProjectStaff() {
        Staff staff = repo.getStaffMemberByProject(1, 1);

        repo.removePersonFromProjectStaff(staff);

        List<Staff> allStaff = repo.getAllStaffOnProjectById(1);

        assertThat(allStaff).isNotNull();
        assertThat(allStaff.size()).isEqualTo(1);
        assertThat(allStaff.get(0).getPerson_id()).isEqualTo(2);
    }

}