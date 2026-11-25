package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.*;
import ek.dk.smartprojectplaner.utility.TaskRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class TaskRepo {
    private final JdbcTemplate jdbcTemplate;

    public TaskRepo(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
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
                task.getDesc(),
                subProjectId);
    }

}
