package ek.dk.smartprojectplaner.utility;

import ek.dk.smartprojectplaner.model.AppUser;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class AppUserRowMapper implements RowMapper<AppUser> {
    @Override
    public AppUser mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new AppUser(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("password_hash"),
                rs.getBoolean("is_admin")
        );
    }
}
