package ek.dk.smartprojectplaner.utility;

import ek.dk.smartprojectplaner.model.SubTask;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SubTaskRowMapper implements RowMapper<SubTask> {
    @Override
    public SubTask mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new SubTask(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getDate("start_date").toLocalDate(),
                rs.getDate("end_date").toLocalDate(),
                rs.getInt("task_id")
        );
    }
}
