package ek.dk.smartprojectplaner.service;
//Ansvarlig: Amanda

import ek.dk.smartprojectplaner.exception.DatabaseOperationException;
import ek.dk.smartprojectplaner.exception.DuplicateIdException;
import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.repository.SubProjectRepo;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubProjectService {
    private final SubProjectRepo repo;

    public SubProjectService(SubProjectRepo repo) {
        this.repo = repo;
    }

    public List<SubProject> getAllSubProjectsByProjectId(int projectId) {
        return repo.getAllSubProjectsByProjectId(projectId);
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
        return repo.findSubprojectById(subprojectId);
    }

    public void editSubproject(SubProject subProject) {
        repo.editSubproject(subProject);
    }

    public void deleteSubproject(int subprojectId) {
        repo.deleteSubproject(subprojectId);
    }

    public List<Task> getAllTaskFromSubProject(int subprojectId) {
        return repo.getAllTaskFromSubProject(subprojectId);
    }
}
