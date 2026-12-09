package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.service.*;
import ek.dk.smartprojectplaner.service.AppUserService;
import ek.dk.smartprojectplaner.service.ProjectService;
import ek.dk.smartprojectplaner.service.SubProjectService;
import ek.dk.smartprojectplaner.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ProjectController {
    private final ProjectService service;
    private final AppUserService appUserService;
    private final SubProjectService subProjectService;
    private final TaskService taskService;
    private final Calculator calculator;

    public ProjectController(ProjectService service, AppUserService appUserService, SubProjectService subProjectService,
                             TaskService taskService, Calculator calculator) {
        this.service = service;
        this.appUserService = appUserService;
        this.subProjectService = subProjectService;
        this.taskService = taskService;
        this.calculator = calculator;

    }

    @GetMapping("/{id}/project-dashboard")
    public String showProjectDashboard(@PathVariable int id, Model model) {
        model.addAttribute("project", service.getProjectById(id));
        model.addAttribute("subprojects", subProjectService.getAllSubProjectsByProjectId(id));
        model.addAttribute("tasks", taskService.getAllTasksOfProject(id));
        double totalWorkHours = calculator.calculateTotalWorkingHoursPerProject(id);
        model.addAttribute("totalWorkHours", totalWorkHours);

        List<Staff> staffList = calculator.getAllStaffOnProjectById(id);
        List<Map<String, Object>> staffData = new ArrayList<>();

        for (Staff staff : staffList) {
            Map<String, Object> data = new HashMap<>();
            data.put("staff", staff);
            data.put("workHours", staff.getTotalWorkHours());
            data.put("requiredHours", calculator.calculateRequiredWorkingHoursPerPerson(staff));
            data.put("remainingHours", calculator.calculateRemainingWorkingHours(staff));
            staffData.add(data);
        }

        model.addAttribute("staffData", staffData);

        //model.addAttribute("staff", service.getStaff(id));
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

    //GET-endpoint, til at opdatere antal timer af råmateriale på et bestemt projekt
    //Returnere html siden "update-raw-material"
    @GetMapping("{id}/update-raw-material")
    public String updateRawMaterial(@PathVariable int id, Model model) {
        Project project = service.getProjectById(id);
        model.addAttribute("project", project);
        model.addAttribute("addedMaterial", project.getRawMaterial());
        return "update-raw-material";
    }

    //POST-endpointet, der gemmer de nye oplysninger fra GET-endpointet "{id}/update-raw-material"
    // og lægger dem til de allerede eksisterende værdier fra projektets råmateriale.
    //Returnere html-siden "update-raw-material-success"
    @PostMapping("{id}/update-raw-material")
    public String updateRawMaterial(@ModelAttribute("project") Project project, @RequestParam(required = false) Float raw_material) {
        service.updateRawMaterial(project, raw_material);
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

    //GET-endpoint, der tilføjer en eksisterende person til et projekt
    //Returnere html siden "add-person-to-project-staff"
    @GetMapping("/{id}/add-person-to-project-staff")
    public String addPersonToProjectStaff(@PathVariable int id, Model model, Staff staff) {
        model.addAttribute("projectId", id);
        model.addAttribute("persons", service.getRemainingPersons(id));
        model.addAttribute("staff", staff);
        return "add-person-to-project-staff";
    }

    //POST-endpoint, der gemmer den nytilføjet person til projektets staff
    //Returnere html siden "save-person-to-project-staff"
    @PostMapping("/{id}/save-person-to-project-staff")
    public String savePersonToProjectStaff(@PathVariable int id, Model model, @ModelAttribute Staff staff) {
        model.addAttribute("projectId", id);
        model.addAttribute("staff", staff);
        service.addPersonToProjectStaff(staff);
        return "save-person-to-project-staff";
    }

    //GET-endpoint, der fjerner en person fra projektets staff
    //Returnere html siden "remove-person-from-project-staff"
    @GetMapping("/{id}/remove-person-from-project-staff")
    public String removePersonToProjectStaff(@PathVariable int id, Model model) {
        model.addAttribute("staff", service.getAllStaffOnProjectById(id));
        model.addAttribute("id", id);
        return "remove-person-from-project-staff";
    }

    //POST-endpoint, der gemmer den nye liste af projektets staff
    //Returnere html siden "removed-from-project-staff"
    @PostMapping("/{id}/remove-person-from-project-staff")
    public String updateProjectStaff(@PathVariable int id, Model model, @ModelAttribute Staff staff) {
        model.addAttribute("staff", staff);
        model.addAttribute("id", id);
        service.removePersonFromProjectStaff(staff);
        return "removed-from-project-staff";
    }

}
