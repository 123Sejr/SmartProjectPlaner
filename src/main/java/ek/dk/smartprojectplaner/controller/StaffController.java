package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.service.StaffService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StaffController {
    private final StaffService service;

    public StaffController(StaffService service) {
        this.service = service;
    }

    @GetMapping("edit-staff/{projectId}/{personId}")
    public String editStaff(Model model, @PathVariable int projectId, @PathVariable int personId) {
        Staff staff = service.getStaff(projectId, personId);
        model.addAttribute("staff", staff);
        return "edit-staff";
    }

    @PostMapping("edit-staff/{projectId}/{personId}")
    public String updateStaff(@ModelAttribute Staff staff,
                              @PathVariable int projectId,
                              @PathVariable int personId) {

        staff.setProject_id(projectId);
        staff.setPerson_id(personId);

        service.editStaff(staff);

        return "update-staff";

    }
}
