package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TaskRepo {
    private final JdbcTemplate jdbcTemplate;

    public TaskRepo(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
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
