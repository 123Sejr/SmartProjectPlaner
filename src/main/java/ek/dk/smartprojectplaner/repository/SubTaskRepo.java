package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.utility.SubTaskRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SubTaskRepo {
    private final JdbcTemplate jdbcTemplate;

    public SubTaskRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //Metode der henter alle delopgaver, der er tilknyttet til et bestemt opgave/opgaveId
    public List<SubTask> getAllSubTasksByTaskId(int taskId) {
        String sql = """
                SELECT id, name, description, start_date, end_date, task_id
                FROM sub_task
                WHERE task_id = ?
                """;
        return jdbcTemplate.query(sql, new SubTaskRowMapper(), taskId);
    }

    //Opretter en ny delopgave, der er tilknyttet en bestemt opgave
    public void createSubTask(SubTask subTask, int taskId) {
        String sql = """
                INSERT INTO sub_task (name, description, start_date, end_date, task_id)
                VALUES (?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(
                sql,
                subTask.getName(),
                subTask.getDescription(),
                subTask.getStartDate(),
                subTask.getEndDate(),
                subTask.getTaskId()
        );
    }
}
