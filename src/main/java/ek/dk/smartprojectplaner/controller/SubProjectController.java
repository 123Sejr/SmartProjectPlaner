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

}
