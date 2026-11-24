package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProjectController {
    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @PostMapping("/add-project")
    public String addProject(Model model, Project project) {
        model.addAttribute("project", service.addProject(project);
        return "/add-project-success";
    }



    @GetMapping("/projects")
    public String getAllProjects(Model model) {
        model.addAttribute("projects", service.getAllProjects());
        return "projects";
    }
}
