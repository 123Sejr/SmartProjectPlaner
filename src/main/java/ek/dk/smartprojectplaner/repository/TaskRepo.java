package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.*;
import ek.dk.smartprojectplaner.utility.PersonRowMapper;
import ek.dk.smartprojectplaner.utility.StaffRowMapper;
import ek.dk.smartprojectplaner.utility.TaskRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class TaskRepo {
    private final JdbcTemplate jdbcTemplate;
    private final SubTaskRepo subTaskRepo;

    public TaskRepo(JdbcTemplate jdbcTemplate, SubTaskRepo subTaskRepo){
        this.jdbcTemplate = jdbcTemplate;
        this.subTaskRepo = subTaskRepo;
    }

    public Task getTaskFromId(int id){
        String sql = """
                SELECT * FROM task
                WHERE id = ?
                """;

        return jdbcTemplate.queryForObject(sql, new TaskRowMapper(), id);
    }

    // returnerer alle tasks der hører til et bestemt subproject
    public List<Task> getAllTasksOfSubProject(int subProjectId){
        String sql = """
                SELECT * FROM task
                WHERE subproject_id = ?
                """;

        return jdbcTemplate.query(sql, new TaskRowMapper(), subProjectId);
    }

    // returnerer alle tasks der hører til et bestemt project (ie alle tasks fra alle subprojects under et givent project)
    public List<Task> getAllTasksOfProject(int projectId){
        String sql = """
                SELECT * FROM task
                JOIN sub_project on task.subproject_id = sub_project.id
                WHERE sub_project.project_id = ?
                """;

        return jdbcTemplate.query(sql, new TaskRowMapper(), projectId);
    }

    // oprette task. id sættes automatisk af databasen
    public void createTask(Task task, int subProjectId){
        String sql = """
                INSERT INTO task (name, start_date, end_date, description, subproject_id)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                task.getName(),
                task.getStartDate(),
                task.getEndDate(),
                task.getDescription(),
                subProjectId);
    }

    // Sætter alle parametre (pånær id'er) i task til værdier modtaget
    public void editTask(Task task){
        String sql = """
                UPDATE task
                SET name = ?,
                description = ?,
                start_date = ?,
                end_date = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(sql,
                task.getName(),
                task.getDescription(),
                task.getStartDate(),
                task.getEndDate(),
                task.getId());
    }

    // Tager imod en task of sletter den
    public void deleteTask(Task task){

        jdbcTemplate.update("DELETE FROM task_assignee WHERE task_id = ?", task.getId());

        // Sletter alle subtasks associeret med task
        jdbcTemplate.update("DELETE FROM sub_task WHERE task_id = ?", task.getId());

        // Sletter task
        jdbcTemplate.update("DELETE FROM task WHERE id = ?", task.getId());
    }


    //Henter de personer der er assigned til en bestemt task/opgave
    public List<Person> getAssignee(int taskId) {
        String sql = """
                SELECT person.id, person.name, person.role, task.name, task.id
                FROM task_assignee
                JOIN person
                ON task_assignee.person_id = person.id
                JOIN task
                ON task_assignee.task_id = task.id
                WHERE task_id = ?
                """;
        return jdbcTemplate.query(sql, new PersonRowMapper(), taskId);
    }

    public int getProjectIdByTaskId(int taskId){
        String sql = """
                SELECT project.id
                FROM sub_project
                JOIN project
                ON project.id = sub_project.project_id
                JOIN task
                ON task.subproject_id = sub_project.id
                WHERE task.id = ?
                """;

        return jdbcTemplate.queryForObject(sql, Integer.class, taskId);
    }


    //Henter den staff der er tilknyttet et bestemt projekt
    public List<Staff> getStaffFromProject(int projectId) {
        String sql = """
                SELECT person.name, person.role, project.name, person_id, project_id, work_hours, weeks_hired, project.id
                FROM staff
                JOIN person
                ON staff.person_id = person.id
                JOIN project
                ON staff.project_id = project.id
                WHERE project_id = ?
                ORDER BY person.name
                """;
        return jdbcTemplate.query(sql, new StaffRowMapper(), projectId);
    }

    //Tilføjer staff til en opgave
    public void addStaffToTaskAssignee(TaskAssignee taskAssignee) {
        String sql = """
                INSERT INTO task_assignee (person_id, task_id)
                VALUES (?, ?)
                """;
        jdbcTemplate.update(
                sql,
                taskAssignee.getPersonId(),
                taskAssignee.getTaskId()
        );
    }

    //Fjerner en staff fra task assignee/en opgave
    public void removeStaffFromTaskAssignee(TaskAssignee taskAssignee) {
        jdbcTemplate.update("DELETE FROM task_assignee WHERE person_id = ?", taskAssignee.getPersonId());
    }

}
