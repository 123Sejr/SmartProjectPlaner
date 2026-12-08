package ek.dk.smartprojectplaner.repository;

import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.utility.ProjectRowMapper;
import ek.dk.smartprojectplaner.utility.StaffRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProjectRepo {

    private final JdbcTemplate jdbcTemplate;
    private final ProjectRowMapper projectRowMapper;
    private final StaffRowMapper staffRowMapper;


    public ProjectRepo(JdbcTemplate jdbcTemplate, ProjectRowMapper projectRowMapper, StaffRowMapper staffRowMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.projectRowMapper = projectRowMapper;
        this.staffRowMapper = staffRowMapper;

    }

    public void createProject(Project project) {
        String sql = """
                INSERT INTO project (name, start_date, end_date, description, raw_material, post_producer)
                VALUES (?, ?, ?, ?, ?, ?)""";

        jdbcTemplate.update(
                sql,
                project.getName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getDesc(),
                project.getRawMaterial(),
                project.getPostProducerId()
        );

    }

    public Project getProjectById(int id) {
        String sql = "SELECT * FROM project WHERE id = ?";

        return jdbcTemplate.queryForObject(sql, projectRowMapper, id);
    }



    public void editProject(Project project) {
        String sql = """
                UPDATE project
                SET name = ?,
                start_date = ?,
                end_date = ?,
                description = ?,
                post_producer = ?
                WHERE id = ?""";

        jdbcTemplate.update(
                sql,
                project.getName(),
                project.getStartDate(),
                project.getEndDate(),
                project.getDesc(),
                project.getPostProducerId(),
                project.getId()

        );

    }


    //Opdatere antal timer af råmateriale for et bestemt projekt
    public void updateRawMaterial(Project project, Float addedMaterial) {
        String sql = """
                UPDATE project
                SET raw_material = raw_material + ?
                WHERE id = ?""";

        jdbcTemplate.update(
                sql,
                addedMaterial,
                project.getId()
        );
    }

    public void deleteProject(int id) {
        String sql = "DELETE FROM project WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }



    public List<Project> getAllProjects() {
            String sql = "SELECT * FROM project";

            return jdbcTemplate.query(sql, projectRowMapper);

    }

    public Staff getStaffMemberByProject(int projectId, int personId) {
        String sql = """
                SELECT
                person.id,
                person.name,
                person.role,
                staff.person_id,
                staff.project_id,
                staff.weeks_hired,
                staff.work_hours
                FROM staff
                INNER JOIN person
                    ON staff.person_id = person.id
                    WHERE staff.project_id= ?
                    AND person.id = ?;
                """;

        return jdbcTemplate.queryForObject(sql, staffRowMapper, projectId, personId);

    }

    public List<Staff> getAllStaffOnProjectById(int projectId){
        String sql = """
                SELECT
                person.id, person.name, person.role,
                staff.person_id, staff.project_id, staff.weeks_hired, staff.work_hours
                FROM staff
                INNER JOIN person
                    ON staff.person_id = person.id
                    WHERE staff.project_id= ?
                """;

        return jdbcTemplate.query(sql, staffRowMapper, projectId);
    }

    public String getPersonNameById(int id) {
        String sql = """
                SELECT name
                FROM person
                WHERE id = ?
                """;

        return jdbcTemplate.queryForObject(sql, String.class, id);
    }
    }
    //Tilføjer en person til et projekt
    public void addPersonToProjectStaff(Staff staff) {
        String sql = """
                INSERT INTO staff (person_id, project_id, work_hours, weeks_hired)
                VALUES (?,?,?,?)
                """;
        jdbcTemplate.update(
                sql,
                staff.getPerson_id(),
                staff.getProject_id(),
                staff.getWorkHours(),
                staff.getWeeksHired()
        );

    }

    //Henter alle personer, der er oprettet i databasen
    public List<Person> getAllPersons() {
        String sql = """
                SELECT * FROM person
                ORDER BY name
                """;
        return jdbcTemplate.query(sql, new PersonRowMapper());
    }

    //Henter alt staff der er tilknyttet et projekt
    public List<Person> getStaff(int projectId) {
        String sql = """
                SELECT person.name, person.role, project.name, person_id, project_id, work_hours, weeks_hired, project.id
                FROM staff
                JOIN person
                ON staff.person_id = person.id
                JOIN project
                ON staff.project_id = project.id
                WHERE project_id = ?
                ORDER BY person.name
                """;
        return jdbcTemplate.query(sql, new PersonRowMapper(), projectId);
    }

    //VIRKER IKKE :(
    //Henter alle de personer som ikke er tilknyttet et projekt
    public List<Person> getRemainingPersons(int projectId) {
        List<Person> allPersons = getAllPersons();
        List<Person> staff = getStaff(projectId);

        allPersons.removeAll(staff);

        /*for(Person person : allPersons) {
            if(staff.contains(person)) {
                allPersons.remove(person);
            }
        }*/

        return allPersons;
    }


}
