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

    public Staff getStaff(int projectId, int personId) {
        String sql = """
                        SELECT staff.person_id, staff.project_id,
                        staff.weeks_hired, staff.work_hours,
                        person.name, person.role
                        FROM staff
                        JOIN person ON staff.person_id = person.id
                        WHERE staff.project_id = ? AND staff.person_id = ?
                """;
        return jdbcTemplate.queryForObject(sql, new StaffRowMapper(), projectId, personId);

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
                staff.getWeeksHired(),
                staff.getWorkHours(),
                staff.getPerson_id(),
                staff.getProject_id()
        );


    }
}
