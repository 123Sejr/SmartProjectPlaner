package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.*;
import ek.dk.smartprojectplaner.utility.ProjectRowMapper;
import ek.dk.smartprojectplaner.utility.StaffRowMapper;
import ek.dk.smartprojectplaner.utility.PersonRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class ProjectRepo {

    private final JdbcTemplate jdbcTemplate;
    private final ProjectRowMapper projectRowMapper;
    private final StaffRowMapper staffRowMapper;
    private final SubProjectRepo subProjectRepo;
    private final TaskRepo taskRepo;
    private final SubTaskRepo subTaskRepo;


    public ProjectRepo(JdbcTemplate jdbcTemplate, ProjectRowMapper projectRowMapper, StaffRowMapper staffRowMapper, SubProjectRepo subProjectRepo, TaskRepo taskRepo, SubTaskRepo subTaskRepo) {
        this.jdbcTemplate = jdbcTemplate;
        this.projectRowMapper = projectRowMapper;
        this.staffRowMapper = staffRowMapper;
        this.subProjectRepo = subProjectRepo;
        this.taskRepo = taskRepo;
        this.subTaskRepo = subTaskRepo;
    }

    public int createProject(Project project) {
        String sql = """
                INSERT INTO project (name, start_date, end_date, description, raw_material, post_producer)
                VALUES (?, ?, ?, ?, ?, ?)""";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
                    PreparedStatement ps = connection.prepareStatement(
                            sql, Statement.RETURN_GENERATED_KEYS
                    );
                    ps.setString(1, project.getName());
                    ps.setDate(2, java.sql.Date.valueOf(project.getStartDate()));
                    ps.setDate(3, java.sql.Date.valueOf(project.getEndDate()));
                    ps.setString(4, project.getDesc());
                    ps.setFloat(5, project.getRawMaterial());
                    ps.setInt(6, project.getPostProducerId());
                    return ps;
                },
                keyHolder
        );
        Number key = keyHolder.getKey();
        return key.intValue();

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
                raw_material = ?,
                post_producer = ?
                WHERE id = ?""";

        jdbcTemplate.update(
                sql,
                project.getName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getDesc(),
                project.getPostProducerId(),
                project.getRawMaterial(),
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
        List<SubProject> subProjects = subProjectRepo.getAllSubProjectsByProjectId(id);

        for (SubProject subProject : subProjects) {
            List<Task> tasks = taskRepo.getAllTasksOfSubProject(subProject.getId());

            for (Task task : tasks) {
                List<SubTask> subTasks = subTaskRepo.getAllSubTasksByTaskId(task.getId());
                for (SubTask subTask : subTasks) {
                    subTaskRepo.deleteSubTask(subTask);
                }
                taskRepo.deleteTask(task);
            }
            subProjectRepo.deleteSubproject(subProject.getId());
        }
        jdbcTemplate.update("DELETE FROM staff WHERE project_id = ?", id);
        jdbcTemplate.update("DELETE FROM project WHERE id = ?", id);
    }


    public List<Project> getAllProjects() {
        String sql = "SELECT * FROM project";

        return jdbcTemplate.query(sql, projectRowMapper);

    }

    public Staff getStaffMemberByProject(int projectId, int personId) {
        String sql = """
                SELECT
                person.id,
                person.name,
                person.role,
                staff.person_id,
                staff.project_id,
                staff.weeks_hired,
                staff.work_hours
                FROM staff
                INNER JOIN person
                    ON staff.person_id = person.id
                    WHERE staff.project_id= ?
                    AND person.id = ?;
                """;

        return jdbcTemplate.queryForObject(sql, staffRowMapper, projectId, personId);

    }

    public List<Staff> getAllStaffOnProjectById(int projectId) {
        String sql = """
                SELECT
                person.id, person.name, person.role,
                staff.person_id, staff.project_id, staff.weeks_hired, staff.work_hours
                FROM staff
                INNER JOIN person
                    ON staff.person_id = person.id
                    WHERE staff.project_id= ?
                ORDER BY person.name
                """;

        return jdbcTemplate.query(sql, staffRowMapper, projectId);
    }

    public String getPersonNameById(int id) {
        String sql = """
                SELECT name
                FROM person
                WHERE id = ?
                """;

        return jdbcTemplate.queryForObject(sql, String.class, id);
    }

    //Tilføjer en person til et projekt
    public void addPersonToProjectStaff(Staff staff) {
        String sql = """
                INSERT INTO staff (person_id, project_id, work_hours, weeks_hired)
                VALUES (?,?,?,?)
                """;
        jdbcTemplate.update(
                sql,
                staff.getPerson_id(),
                staff.getProject_id(),
                staff.getWorkHours(),
                staff.getWeeksHired()
        );
    }

    public void removePersonFromProjectStaff(Staff staff) {
        jdbcTemplate.update("DELETE FROM task_assignee WHERE person_id = ?", staff.getPerson_id());
        jdbcTemplate.update("DELETE FROM staff WHERE person_id = ?", staff.getPerson_id());
    }


    //Henter alle personer, der er oprettet i databasen
    public List<Person> getAllPersons() {
        String sql = """
                SELECT * FROM person
                ORDER BY name
                """;
        return jdbcTemplate.query(sql, new PersonRowMapper());
    }


    //Henter alle de personer som ikke er tilknyttet et projekt
    //Nummer to SELECT finder alle de personers id, som er på projektet. Den er i parantes, så den bliver afviklet først.
    //Derefter henter den første SELECT de personer ud og returnere de personer, som ikke er på den liste.
    public List<Person> getRemainingPersons(int projectId) {
        String sql = """
                SELECT * FROM Person
                WHERE id NOT IN (SELECT person_id FROM Staff WHERE project_id = ?)
                """;
        return jdbcTemplate.query(sql, new PersonRowMapper(), projectId);
    }


}
