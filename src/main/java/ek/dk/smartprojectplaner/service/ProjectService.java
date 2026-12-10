package ek.dk.smartprojectplaner.service;


import ek.dk.smartprojectplaner.exception.DatabaseOperationException;
import ek.dk.smartprojectplaner.exception.DuplicateIdException;
import ek.dk.smartprojectplaner.exception.NotFoundException;
import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.repository.ProjectRepo;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepo repo;

    public ProjectService(ProjectRepo repo) {
        this.repo = repo;
    }

    public int createProject(Project project) {
        int projectId;
        try {
            projectId = repo.createProject(project);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateIdException("Id: " + project.getId() + " eksisterer allerede.", e);
        } catch (DataAccessException e) {
            throw new DatabaseOperationException("Projekt kunne ikke oprettes.", e);
        }
        return projectId;
    }

    public Project getProjectById(int id) {
        try {
            return repo.getProjectById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Project not found, stupid!");
        }
    }

    public void editProject(Project project) {
        try {
            repo.editProject(project);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Projekt ikke fundet");
        }
    }

    public void updateRawMaterial(Project project, Float addedMaterial) {
        try {
            repo.updateRawMaterial(project, addedMaterial);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Projekt ikke fundet");
        }
    }

    // @Transactional Spring annotation er et forslag fra AI!
    // Sikrer, at alle sletninger udføres som én samlet transaktion.
    // Hvis en af sletningerne fejler, rulles alle ændringer tilbage,
    // så databasen ikke efterlades i en delvist opdateret tilstand.
    @Transactional
    public void deleteProject(int id) {
        try {
            repo.deleteProject(id);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Projekt ikke fundet.");
        }
    }

    public List<Project> getAllProjects() {
        return repo.getAllProjects();
    }

    public List<Staff> getAllStaffOnProjectById(int projectId) {
        return repo.getAllStaffOnProjectById(projectId);
    }

    public String getPersonNameById(int id) {
        return repo.getPersonNameById(id);
    }
    public void addPersonToProjectStaff(Staff staff) {
        try {
            repo.addPersonToProjectStaff(staff);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Personen blev ikke fundet");
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateIdException("Person med id: " + staff.getPerson_id() + " er allerede tilføjet.", e);
        }
    }

    public void removePersonFromProjectStaff(Staff staff) {
        try {
            repo.removePersonFromProjectStaff(staff);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Staff blev ikke fundet");
        }
    }

    public List<Person> getAllPersons() {
        return repo.getAllPersons();
    }

    public List<Person> getRemainingPersons(int projectId) {
        return repo.getRemainingPersons(projectId);
    }
}
