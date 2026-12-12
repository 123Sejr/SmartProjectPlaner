package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.*;
import ek.dk.smartprojectplaner.repository.TaskRepo;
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
    private final TaskRepo taskRepo;

    public ProjectController(ProjectService service, AppUserService appUserService, SubProjectService subProjectService,
                             TaskService taskService, Calculator calculator, TaskRepo taskRepo) {
        this.service = service;
        this.appUserService = appUserService;
        this.subProjectService = subProjectService;
        this.taskService = taskService;
        this.calculator = calculator;
        this.taskRepo = taskRepo;
    }

    @GetMapping("/{id}/project-dashboard")
    public String showProjectDashboard(@PathVariable int id, Model model) {
        model.addAttribute("project", service.getProjectById(id));

        // Opretter liste af projektets subprojects
        List<SubProject> subProjects = subProjectService.getAllSubProjectsByProjectId(id);

        // Opretter liste af maps, der skal indeholder subprojects og en liste af deres associerede tasks
        List<Map<String, Object>> tasksPerSubProject = new ArrayList<>();

        // går igennem hvert subproject og opretter en map for hver af dem, som indeholder det givne subproject og dets tasks
        for (SubProject subProject : subProjects) {
            Map<String, Object> data = new HashMap<>();
            data.put("subProject", subProject);

            List<Task> tasks = subProjectService.getAllTaskFromSubProject(subProject.getId());
            data.put("tasks", tasks);

            List<Map<String, Object>> mapInMapList = new ArrayList<>();
            for (Task task : tasks) {
                Map<String, Object> mapInMap = new HashMap<>();
                // for hver task, tilføj en liste af de assignees der er assigned til den task
                List<Person> assignees = taskRepo.getAssignee(task.getId());
                mapInMap.put("assignees", assignees);
                mapInMapList.add(mapInMap);
            }

            data.put("mapInMapList", mapInMapList);

            tasksPerSubProject.add(data);
        }

        System.out.println(tasksPerSubProject);

        // tilføjer listen af maps, så den kan loopes igennem i html med thymeleaf. først loopes der på selve mappen,
        // siden per task
        model.addAttribute("tasksPerSubProject", tasksPerSubProject);

        double totalWorkHours = calculator.calculateTotalWorkingHoursPerProject(id);
        model.addAttribute("totalWorkHours", totalWorkHours);

        // opretter en liste af staff, der er tilknyttet projektet (har det som foreign key)
        List<Staff> staffList = calculator.getAllStaffOnProjectById(id);

        // I et enkelt thymeleaf for each loop, skal der bruges data både fra staff objekterne
        // og fra udregninger, der relaterer sig både til det staff objekt og til projects rawMaterial
        // For at kunne loopes igennem denne data, oprettes en liste af Maps, hvor både staff objekter
        // og relaterede udregninger ligger

        // Opretter en tom liste af Maps
        List<Map<String, Object>> staffData = new ArrayList<>();

        // opretter en Map for hver staff i den staffList, vi oprettede foroven.
        // Derefter tilføjes data til den nyoprettede Map.
        // Hver map indeholder således et Staff objekt og resultaterne af relaterede udregninger
        for (Staff staff : staffList) {
            Map<String, Object> data = new HashMap<>();
            data.put("staff", staff);

            // antal timer en freelancer er hyret til pt (ugentlige arbejdstimer * uger hyret)
            data.put("hoursAvailable", calculator.calculateTotalWorkingHoursPerPerson(staff));

            // det antal timer en freelancer skal bruger, for at udføre sit arbejde, baseret på mængden af råmateriale
            data.put("hoursRequired", calculator.calculateRequiredWorkingHoursPerPerson(staff));

            // capacity er den procent hoursRequired udgør af hoursAvailable
            data.put("capacity", calculator.calculateWorkingHourCapacity(staff));

            // runder resultatet ned til 2 decimaler
            data.put("printableCapacity", String.format("%.2f", calculator.calculateWorkingHourCapacity(staff)));

            // variabel der indeholder procentudregningen sammen med den nødvendige formatering til
            // at sætte bredden af en bar (--w er variablen for width, der bruges a stylesheet'et)
            data.put("capacityVar", "--w:" + calculator.calculateWorkingHourCapacity(staff) + "%");

            // hoursRequired som bredde variabel
            data.put("pixelRequired", "--w:" + calculator.calculateRequiredWorkingHoursPerPerson(staff) + "px");

            // hoursAvailable som bredde variabel
            data.put("pixelAvailable", "--w:" + calculator.calculateTotalWorkingHoursPerPerson(staff) + "px");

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
        int projectId = service.createProject(project);
        return "redirect:/" + projectId + "/create-subproject";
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
