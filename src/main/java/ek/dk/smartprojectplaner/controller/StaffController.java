package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.service.PersonService;
import ek.dk.smartprojectplaner.service.StaffService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StaffController {
    private final StaffService staffService;
    private final PersonService personService;

    public StaffController(StaffService staffService, PersonService personService) {
        this.staffService = staffService;
        this.personService = personService;
    }

    @GetMapping("edit-staff/{projectId}/{personId}")
    public String editStaff(Model model, @PathVariable int projectId, @PathVariable int personId) {
        Staff staff = staffService.getStaff(projectId, personId);
        Person person = personService.getPersonById(personId);
        model.addAttribute("staff", staff);
        model.addAttribute("person", person);
        return "edit-staff";
    }

    @PostMapping("edit-staff/{projectId}/{personId}")
    public String updateStaff(@ModelAttribute Staff staff,
                              @PathVariable int projectId,
                              @PathVariable int personId,
                              @RequestParam String name) {

        staff.setProject_id(projectId);
        staff.setPerson_id(personId);

        staffService.editStaff(staff);
        personService.updatePersonName(personId, name);

        return "redirect:/" + projectId + "/project-dashboard";

    }
}
