package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.service.SubTaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SubTaskController {
    private final SubTaskService service;

    public SubTaskController(SubTaskService service) {
        this.service = service;
    }

    //GET-endpoint, der opretter en ny delopgave tilknyttet en bestemt opgave
    //Returnere html siden "create-subtask-form"
    @GetMapping("/{taskId}/create-subtask")
    public String createSubtask(@PathVariable int taskId, Model model) {
        model.addAttribute("taskId", taskId);
        return "create-subtask-form";
    }

    //POST-endpoint, der gemmer den nye delopgave.
    //Returnere html siden "save-subtask"
    @PostMapping("/{taskId}/save-subtask")
    public String saveNewSubtask(@PathVariable int taskId, Model model, @ModelAttribute SubTask subTask) {
        model.addAttribute("taskId", taskId);
        model.addAttribute("subTask", subTask);
        service.createSubTask(subTask, taskId);
        return "save-subtask";
    }
}
