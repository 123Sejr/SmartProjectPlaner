package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.utility.StaffRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StaffRepo {
    private final JdbcTemplate jdbcTemplate;


    public StaffRepo(JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    public void editStaff(Staff staff) {
        String sql = """
                UPDATE staff
                SET weeks_hired = ?,
                    work_hours = ?
                WHERE person_id = ?
                AND project_id = ?
        """;

        jdbcTemplate.update(sql,
                staff.getName(),
                staff.getWeeksHired(),
                staff.getWorkHours()
                );



    }
}
