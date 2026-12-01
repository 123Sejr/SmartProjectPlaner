package ek.dk.smartprojectplaner.repository;
import ek.dk.smartprojectplaner.model.AppUser;
import ek.dk.smartprojectplaner.utility.AppUserRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppUserRepo {
    private final JdbcTemplate jdbcTemplate;
    private final AppUserRowMapper rowMapper;

    public AppUserRepo(JdbcTemplate jdbcTemplate, AppUserRowMapper rowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.rowMapper = rowMapper;

    }

    public List<AppUser> getAllAppUsers() {
        String sql = "SELECT * FROM app_user";

        return jdbcTemplate.query(sql, rowMapper);

    }

    public List<AppUser> getAllPostProducers() {
        String sql = "SELECT * FROM app_user WHERE is_admin=false";

        return jdbcTemplate.query(sql, rowMapper);

    }

}
