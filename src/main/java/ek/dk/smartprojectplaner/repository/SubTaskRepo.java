package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.utility.PersonRowMapper;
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

    public SubTask getSubTaskById(int id){
        String sql = """
                SELECT *
                FROM sub_task
                WHERE id = ?
                """;

        return jdbcTemplate.queryForObject(sql, new SubTaskRowMapper(), id);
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

    // Sætter alle parametre (pånær id'er) i subtask til værdier modtaget
    public void editSubTask(SubTask subTask){
        String sql = """
                UPDATE sub_task
                SET name = ?,
                description = ?,
                start_date = ?,
                end_date = ?
                WHERE id = ?
                """;

        jdbcTemplate.update(
                sql,
                subTask.getName(),
                subTask.getDescription(),
                subTask.getStartDate(),
                subTask.getEndDate(),
                subTask.getId());
    }

    // Tager imod en subtask of sletter den
    public void deleteSubTask(SubTask subTask){
        jdbcTemplate.update("DELETE FROM sub_task WHERE id = ?", subTask.getId());
    }

    //Henter de personer der er assigned til en bestemt subtask/delopgave
    public List<Person> getAssignee(int subtaskId) {
        String sql = """
                SELECT person.id, person.name, person.role, sub_task.name, sub_task.id
                FROM subtask_assignee
                JOIN person
                ON subtask_assignee.person_id = person.id
                JOIN sub_task
                ON subtask_assignee.subtask_id = sub_task.id
                WHERE sub_task.id = ?
                """;
        return jdbcTemplate.query(sql, new PersonRowMapper(), subtaskId);
    }
}
