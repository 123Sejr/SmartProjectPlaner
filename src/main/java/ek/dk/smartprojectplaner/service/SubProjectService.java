package ek.dk.smartprojectplaner.service;
//Ansvarlig: Amanda

import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.repository.SubProjectRepo;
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
        repo.createSubProject(subProject, projectId);
    }
}
