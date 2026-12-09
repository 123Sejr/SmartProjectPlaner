package ek.dk.smartprojectplaner.utility;

import ek.dk.smartprojectplaner.model.Staff;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class StaffRowMapper implements RowMapper<Staff> {
    @Override
    public Staff mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Staff(
                rs.getInt("person_id"),
                rs.getInt("project_id"),
                rs.getString("name"),
                rs.getDouble("weeks_hired"),
                rs.getDouble("work_hours"),
                rs.getString("role")
        );

    }

}
