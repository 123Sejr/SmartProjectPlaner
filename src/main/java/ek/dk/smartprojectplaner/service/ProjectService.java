package ek.dk.smartprojectplaner.service;


import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.repository.ProjectRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepo repo;

    public ProjectService(ProjectRepo repo) {
        this.repo = repo;
    }

    public void createProject(Project project) {
        repo.createProject(project);
    }

    public Project getProjectById(int id) {
        return repo.getProjectById(id);
    }

    public void editProject(Project project) {
        repo.editProject(project);
    }

    public void deleteProject(int id) {
        repo.deleteProject(id);
    }

    public List<Project> getAllProjects() {
        return repo.getAllProjects();
    }









}
