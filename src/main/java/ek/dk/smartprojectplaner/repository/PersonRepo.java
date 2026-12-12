package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.utility.PersonRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PersonRepo {
    private final JdbcTemplate jdbcTemplate;
    private final PersonRowMapper personRowMapper;

    public PersonRepo(JdbcTemplate jdbcTemplate, PersonRowMapper persontRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.personRowMapper = persontRowMapper;
    }

    public Person getPersonById(int id) {
        String sql = "SELECT * FROM person WHERE id = ?";

        return jdbcTemplate.queryForObject(sql, personRowMapper, id);

    }

    public void updatePersonName(int personId, String name) {
        String sql = "UPDATE person SET name = ? WHERE id = ?";

        jdbcTemplate.update(sql, name, personId);

    }
}
