package ek.dk.smartprojectplaner.repository;
//Ansvarlig: Amanda

import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.utility.SubProjectRowMapper;
import ek.dk.smartprojectplaner.utility.TaskRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SubProjectRepo {
    private final JdbcTemplate jdbcTemplate;
    private final SubTaskRepo subTaskRepo;

    public SubProjectRepo(JdbcTemplate jdbcTemplate, SubTaskRepo subTaskRepo) {
        this.jdbcTemplate = jdbcTemplate;
        this.subTaskRepo = subTaskRepo;
    }

    //Metode der henter alle delprojekterne, der er tilknyttet til et bestemt projekt/projektId
    public List<SubProject> getAllSubProjectsByProjectId(int projectId) {
        String sql = """
                SELECT id, name, description, start_date, end_date, project_id
                FROM sub_project
                WHERE project_id = ?
                """;
        return jdbcTemplate.query(sql, new SubProjectRowMapper(), projectId);
    }

    //Opretter et nyt delprojekt, der er tilknyttet et bestemt projekt
    public void createSubProject(SubProject subProject, int projectId) {
        String sql = """
                INSERT INTO sub_project (name, description, start_date, end_date, project_id)
                VALUES (?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(
                sql,
                subProject.getName(),
                subProject.getDescription(),
                subProject.getStartDate(),
                subProject.getEndDate(),
                subProject.getProjectId()
        );
    }

    //Finder et specifikt delprojekt ud fra dens id
    public SubProject findSubprojectById(int subprojectId) {
        String sql = """
                SELECT * FROM sub_project
                WHERE id = ?
                """;
        return jdbcTemplate.queryForObject(sql, new SubProjectRowMapper(), subprojectId);
    }


    //Redigere et delprojekt
    public void editSubproject(SubProject subProject) {
        String sql = """
                UPDATE sub_project
                SET name = ?,
                description = ?,
                start_date = ?,
                end_date = ?
                WHERE id = ?
                """;
        jdbcTemplate.update(
                sql,
                subProject.getName(),
                subProject.getDescription(),
                subProject.getStartDate(),
                subProject.getEndDate(),
                subProject.getId()
        );
    }

    //Sletter et delprojekt, samt dens opgaver og delopgaver
    public void deleteSubproject(int subprojectId) {
        SubProject subProject = findSubprojectById(subprojectId);
        List<Task> allTasks = getAllTaskFromSubProject(subprojectId);

        if(subProject != null) {
            //Går igennem alle de opgaver der er tilknyttet delprojektet og sletter deres delopgaver
            for(Task task : allTasks) {
                jdbcTemplate.update("DELETE FROM sub_task WHERE task_id = ?", task.getId());
            }
            jdbcTemplate.update("DELETE FROM task WHERE subproject_id = ?", subprojectId);
            jdbcTemplate.update("DELETE FROM sub_project WHERE id = ?", subprojectId);
        } else {
            System.out.println("Ingen delprojekter med det id.");
        }
    }

    //Finder alle de opgaver der er tilknyttet et delprojekt
    public List<Task> getAllTaskFromSubProject(int subprojectId) {
        String sql = """
                SELECT id, name, description, start_date, end_date, subproject_id
                FROM task
                WHERE subproject_id = ?
                """;
        return jdbcTemplate.query(sql, new TaskRowMapper(), subprojectId);
    }

    //Henter alle opgave fra alle de delprojekter der er tilknyttet et bestemt projekt.
    public List<Task> getAllTaskFromSubProjectByProjectId(int projectId) {
        List<SubProject> allSubprojects = getAllSubProjectsByProjectId(projectId);
        List<Task> allTasks = List.of();

        for(SubProject subProject : allSubprojects) {
            allTasks = getAllTaskFromSubProject(subProject.getId());
        }
        System.out.println(allTasks);

        return allTasks;
    }

    public int getProjectIdBySubProjectId(int subProjectId) {
        String sql = """
                    SELECT project_id
                    FROM sub_project
                    WHERE id = ?
                    """;

        return jdbcTemplate.queryForObject(sql, Integer.class, subProjectId);
    }
}
