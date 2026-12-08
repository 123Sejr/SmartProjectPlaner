package ek.dk.smartprojectplaner.service;
//Ansvarlig: Amanda

import ek.dk.smartprojectplaner.exception.DatabaseOperationException;
import ek.dk.smartprojectplaner.exception.DuplicateIdException;
import ek.dk.smartprojectplaner.exception.NotFoundException;
import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.repository.SubProjectRepo;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubProjectService {
    private final SubProjectRepo repo;

    public SubProjectService(SubProjectRepo repo) {
        this.repo = repo;
    }

    public List<SubProject> getAllSubProjectsByProjectId(int projectId) {
        try {
            return repo.getAllSubProjectsByProjectId(projectId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen delprojekter med det projekt id blev fundet");
        }
    }

    public void createSubProject(SubProject subProject, int projectId) {
        try {
            repo.createSubProject(subProject, projectId);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateIdException ("Id: " + subProject.getId() + " eksisterer allerede.", e);
        } catch (DataAccessException e) {
            throw new DatabaseOperationException("Delprojektet kunne ikke oprettes.", e);
        }
    }

    public SubProject findSubprojectById(int subprojectId) {
        try {
            return repo.findSubprojectById(subprojectId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Intet delprojekt med det projekt id blev fundet");
        }
    }

    public void editSubproject(SubProject subProject) {
        try {
            repo.editSubproject(subProject);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Delprojekt blev ikke fundet");
        }
    }

    public void deleteSubproject(int subprojectId) {
        try {
            repo.deleteSubproject(subprojectId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Delprojekt blev ikke fundet");
        }
    }

    public List<Task> getAllTaskFromSubProject(int subprojectId) {
        try {
            return repo.getAllTaskFromSubProject(subprojectId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen opgaver tilknyttet det delprojekt blev fundet");
        }

    }

    public List<Task> getAllTaskFromSubProjectByProjectId(int projectId) {
        try {
            return repo.getAllTaskFromSubProjectByProjectId(projectId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen opgaver blev fundet");
        }
    }

    public int getProjectIdBySubProjectId(int subProjectId) {
        try {
            return repo.getProjectIdBySubProjectId(subProjectId);
        } catch (NullPointerException e) {
            throw new NotFoundException("Problem med konvertering fra Integer til int når int er null");
        }
    }
}
