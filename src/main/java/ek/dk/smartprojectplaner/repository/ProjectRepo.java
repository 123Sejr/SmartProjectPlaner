package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.utility.PersonRowMapper;
import ek.dk.smartprojectplaner.utility.ProjectRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProjectRepo {

    private final JdbcTemplate jdbcTemplate;
    private final ProjectRowMapper projectRowMapper;
    private final PersonRowMapper personRowMapper;


    public ProjectRepo(JdbcTemplate jdbcTemplate, ProjectRowMapper projectRowMapper, PersonRowMapper personRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.projectRowMapper = projectRowMapper;
        this.personRowMapper = personRowMapper;

    }

    public void createProject(Project project) {
        String sql = """
                INSERT INTO project (name, start_date, end_date, description, raw_material, post_producer)
                VALUES (?, ?, ?, ?, ?, ?)""";

        jdbcTemplate.update(
                sql,
                project.getName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getDesc(),
                project.getRawMaterial(),
                project.getPostProducerId()
        );

    }

    public Project getProjectById(int id) {
        String sql = "SELECT * FROM project WHERE id = ?";

        return jdbcTemplate.queryForObject(sql, projectRowMapper, id);

    }



    public void editProject(Project project) {
        String sql = """
                UPDATE project
                SET name = ?,
                start_date = ?,
                end_date = ?,
                description = ?,
                post_producer = ?
                WHERE id = ?""";

        jdbcTemplate.update(
                sql,
                project.getName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getDesc(),
                project.getPostProducerId(),
                project.getId()

        );

    }


    //Opdatere antal timer af råmateriale for et bestemt projekt
    public void updateRawMaterial(Project project, Float addedMaterial) {
        String sql = """
                UPDATE project
                SET raw_material = raw_material + ?
                WHERE id = ?""";

        jdbcTemplate.update(
                sql,
                addedMaterial,
                project.getId()
        );
    }

    public void deleteProject(int id) {
        String sql = "DELETE FROM project WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }



    public List<Project> getAllProjects() {
            String sql = "SELECT * FROM project";

            return jdbcTemplate.query(sql, projectRowMapper);

    }

    public Person getPersonAssignmentByProject(int projectId, int personId) {
        String sql = """
                SELECT
                person.id,
                person.name,
                person.role,
                staff.weeks_hired,
                staff.work_hours
                FROM staff
                INNER JOIN person
                    ON staff.person_id = person.id
                    WHERE staff.project_id= ?
                    AND person.id = ?;
                """;

        return jdbcTemplate.queryForObject(sql, personRowMapper, projectId, personId);


    }

}
