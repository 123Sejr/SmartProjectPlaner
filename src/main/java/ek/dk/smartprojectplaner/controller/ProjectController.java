package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProjectController {
    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/add-project")
    public String addProject(Model model, Project project) {
        model.addAttribute("project", project);
        return "add-project";
    }

    @PostMapping("/add-project")
    public String addProject(Project project) {
        service.addProject(project);
        return "redirect:/add-project-success";
    }

    @GetMapping("/add-project-success")
    public String addProjectSuccess() {
        return "add-project-success";
    }

    @GetMapping("{id}/edit-project")
    public String editProject(@PathVariable int id, Model model) {
        Project project = service.getProjectById(id);
        model.addAttribute("project", project);
        return "edit-project";
    }

    @PostMapping("{id}/edit-project")
    public String editProject(@ModelAttribute("project") Project project) {
        service.editProject(project);
        return "edit-project-success";
    }


    @GetMapping("{id}/show-project")
    public String getProjectById(@PathVariable int id, Model model) {
        model.addAttribute("project", service.getProjectById(id));
        return "show-project";
    }

    @GetMapping("/show-all-projects")
    public String getAllProjects(Model model) {
        List<Project> projects = service.getAllProjects();
        model.addAttribute("projects", projects);
        return "show-all-projects";
    }


}
