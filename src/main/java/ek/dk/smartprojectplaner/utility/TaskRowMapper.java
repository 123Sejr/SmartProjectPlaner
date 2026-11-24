package ek.dk.smartprojectplaner.utility;

import ek.dk.smartprojectplaner.model.Task;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TaskRowMapper implements RowMapper<Task> {

    @Override
    public Task mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Task(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("desc"),
                rs.getDate("start_date").toLocalDate(), // Skal der bruges java navn eller sql navn her?
                rs.getDate("end_date").toLocalDate());
    }
}
