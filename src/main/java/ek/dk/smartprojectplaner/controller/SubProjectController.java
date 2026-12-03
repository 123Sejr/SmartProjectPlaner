package ek.dk.smartprojectplaner.controller;
//Ansvarlig: Amanda

import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.service.SubProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SubProjectController {
    private final SubProjectService service;

    public SubProjectController(SubProjectService service) {
        this.service = service;
    }

    //GET-endpoint, der fremviser et bestemt delprojekt
    //Returnere html siden "show-subproject"
    @GetMapping("/subProject/{subProjectId}")
    public String showSubproject(@PathVariable int subProjectId, Model model) {
        SubProject subProject = service.findSubprojectById(subProjectId);
        model.addAttribute("subProject", subProject);
        return "show-subProject";
    }


    //GET-endpoint, der opretter et nyt delprojekt tilknyttet et bestemt projekt
    //Returnere html siden "create-subproject-form"
    @GetMapping("/{projectId}/create-subproject")
    public String createSubproject(@PathVariable int projectId, Model model) {
        model.addAttribute("projectId", projectId);
        return "create-subproject-form";
    }

    //POST-endpoint, der gemmer det nye delprojekt.
    //Returnere html siden "save-subproject"
    @PostMapping("/{projectId}/save-subproject")
    public String saveNewSubproject(@PathVariable int projectId, Model model, @ModelAttribute SubProject subProject) {
        model.addAttribute("projectId", projectId);
        model.addAttribute("subProject", subProject);
        service.createSubProject(subProject, projectId);
        return "save-subproject";
    }

    //GET-enpointet, til at redigere et delprojekt
    //Returnere html siden "edit-subproject"
    @GetMapping("/edit-subproject/{subprojectId}")
    public String editSubproject(@PathVariable int subprojectId, Model model) {
        SubProject subProject = service.findSubprojectById(subprojectId);
        model.addAttribute("subProject", subProject);
        return "edit-subProject";
    }

    //POST-endpointet, der gemmer de nye oplysninger fra GET-endpointet "/edit-subproject(/{subprojectId}".
    //Returnere html-siden "update-subProject"
    @PostMapping("/update-subProject")
    public String updateSubproject(Model model, @ModelAttribute("subProject") SubProject subProject) {
        model.addAttribute("subProject", subProject);
        service.editSubproject(subProject);
        return "update-subProject";
    }


    //POST-endpoint, der sletter delprojektet, samt dens opgaver og delopgaver.
    //Returnere html siden "delete-subproject"
    @PostMapping("/delete-subproject/{subprojectId}")
    public String deleteSubproject(@PathVariable int subprojectId, Model model) {
        SubProject subProject = service.findSubprojectById(subprojectId);
        model.addAttribute("subProject", subProject);
        service.deleteSubproject(subprojectId);
        return "delete-subproject";
    }



}
