package ek.dk.smartprojectplaner.repository;
//Ansvarlig: Amanda

import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.utility.SubProjectRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class SubProjectRepo {
    private final JdbcTemplate jdbcTemplate;

    public SubProjectRepo(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    //Metode der henter alle delprojekterne, der er tilknyttet til et bestemt projekt/projektId
    public List<SubProject> getAllSubProjectsByProjectId(int projectId) {
        String sql = """
                SELECT id, name, description, start_date, end_date, project_id
                FROM sub_project
                WHERE project_id = ?
                """;
        return jdbcTemplate.query(sql, new SubProjectRowMapper(), projectId);
    }

    //Opretter et nyt delprojekt, der er tilknyttet et bestemt projekt
    public void createSubProject(SubProject subProject, int projectId) {
        String sql = """
                INSERT INTO sub_project (name, description, start_date, end_date, project_id)
                VALUES (?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, subProject.getName());
            ps.setString(2, subProject.getDescription());
            ps.setObject(3, subProject.getStartDate()); //Er setObject det rigtige at bruge her?
            ps.setObject(4, subProject.getEndDate());
            ps.setInt(5, subProject.getProjectId());

            return ps;
        });
    }
}
