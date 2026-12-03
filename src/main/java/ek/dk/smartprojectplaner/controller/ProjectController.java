package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.AppUser;
import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.service.AppUserService;
import ek.dk.smartprojectplaner.service.ProjectService;
import ek.dk.smartprojectplaner.service.SubProjectService;
import ek.dk.smartprojectplaner.service.TaskService;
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
    private final AppUserService appUserService;
    private final SubProjectService subProjectService;
    private final TaskService taskService;

    public ProjectController(ProjectService service, AppUserService appUserService, SubProjectService subProjectService,
                             TaskService taskService) {
        this.service = service;
        this.appUserService = appUserService;
        this.subProjectService = subProjectService;
        this.taskService = taskService;

    }

    @GetMapping("/{id}/project-dashboard")
    public String showProjectDashboard(@PathVariable int id, Model model) {
        model.addAttribute("project", service.getProjectById(id));
        model.addAttribute("subprojects", subProjectService.getAllSubProjectsByProjectId(id));
        model.addAttribute("tasks", taskService.getAllTasksOfProject(id));

        return "project-dashboard";
    }

    @GetMapping("/create-project")
    public String createProject(Model model, Project project) {
        model.addAttribute("project", project);
        model.addAttribute("postProducers", appUserService.getAllPostProducers());
        return "create-project";
    }

    @PostMapping("/create-project")
    public String createProject(@ModelAttribute("project") Project project) {
        service.createProject(project);
        return "redirect:/create-project-success";
    }

    @GetMapping("/create-project-success")
    public String createProjectSuccess() {
        return "create-project-success";
    }

    @GetMapping("{id}/edit-project")
    public String editProject(@PathVariable int id, Model model) {
        Project project = service.getProjectById(id);
        model.addAttribute("project", project);
        model.addAttribute("postProducers", appUserService.getAllPostProducers());
        return "edit-project";
    }

    @PostMapping("{id}/edit-project")
    public String editProject(@ModelAttribute("project") Project project) {
        service.editProject(project);
        return "edit-project-success";
    }

    @GetMapping("{id}/update-raw-material")
    public String updateRawMaterial(@PathVariable int id, Model model) {
        Project project = service.getProjectById(id);
        model.addAttribute("project", project);
        return "update-raw-material";
    }

    @PostMapping("{id}/update-raw-material")
    public String updateRawMaterial(@ModelAttribute("project") Project project) {
        service.updateRawMaterial(project);
        return "update-raw-material-success";
    }


    @GetMapping("{id}/show-project")
    public String getProjectById(@PathVariable int id, Model model) {
        model.addAttribute("project", service.getProjectById(id));
        return "show-project";
    }

    @PostMapping("/{id}/delete-project")
    public String deleteProject(@PathVariable int id) {
        service.deleteProject(id);
        return "delete-project-success";
    }

    @GetMapping("/")
    public String getAllProjects(Model model) {
        List<Project> projects = service.getAllProjects();
        model.addAttribute("projects", projects);
        return "show-all-projects";
    }


}
