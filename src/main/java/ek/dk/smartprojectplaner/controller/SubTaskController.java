package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.model.Task;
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

    //tilgås fra show-task.html
    @GetMapping("/subtask/{subTaskId}/edit")
    public String editSubTask(Model model, @PathVariable int subTaskId){
        SubTask subTask = service.getSubTaskById(subTaskId);
        model.addAttribute("subTask", subTask);
        return "edit-subtask";
    }

    @PostMapping("/subtask/{subTaskId}/update")
    public String updateSubTask(Model model, @ModelAttribute SubTask subTask){
        service.editSubTask(subTask);
        model.addAttribute("subTask", subTask);
        return "update-subtask";
    }

    @PostMapping("subtask/{subTaskId}/delete")
    public String deleteTask(Model model, @PathVariable int subTaskId){
        SubTask subTask = service.getSubTaskById(subTaskId);
        model.addAttribute("subTask", subTask);
        service.deleteTask(subTask);
        return "delete-subtask";
    }
}
