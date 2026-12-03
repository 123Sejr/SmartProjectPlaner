package ek.dk.smartprojectplaner.utility;

import ek.dk.smartprojectplaner.model.Project;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

//@Component bliver brugt fordi den bliver injected i ProjectRepo.
//Uden @Component skal man bruge "new ProjectRowMapper" i hver query
@Component
public class ProjectRowMapper implements RowMapper<Project> {
    @Override
    public Project mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Project(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getDate("start_date").toLocalDate(),
                rs.getDate("end_date").toLocalDate(),
                rs.getFloat("raw_material"),
                rs.getInt("post_producer"));
    }
}
