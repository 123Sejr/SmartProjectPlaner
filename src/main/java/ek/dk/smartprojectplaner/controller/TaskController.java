package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.SubProject;
import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.repository.ProjectRepo;
import ek.dk.smartprojectplaner.service.SubTaskService;
import ek.dk.smartprojectplaner.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class TaskController {
    private final TaskService service;
    private final SubTaskService subTaskService;
    private final ProjectRepo projectRepo;

    public TaskController(TaskService service, SubTaskService subTaskService, ProjectRepo projectRepo) {
        this.service = service;
        this.subTaskService = subTaskService;
        this.projectRepo = projectRepo;
    }

    @GetMapping("task/{taskId}")
    public String showTask(Model model, @PathVariable int taskId){
        Task task = service.getTaskFromId(taskId);
        model.addAttribute(task);
        List<SubTask> subTasks = subTaskService.getAllSubTasksByTaskId(taskId);
        model.addAttribute("subTasks", subTasks);
        model.addAttribute("assignee", service.getAssignee(taskId));
        return "show-task";
    }

    @GetMapping("{subProjectId}/create-task")
    public String createTask(Model model, @PathVariable int subProjectId){
        model.addAttribute("subProjectId", subProjectId);
        // find navnet på subproject og tilføj også det til modelen
        return "create-task";
    }

    @PostMapping("{subProjectId}/save-task")
    public String saveTask(Model model, @PathVariable int subProjectId, @ModelAttribute Task task){
        model.addAttribute("task", task);
        model.addAttribute("subProjectId", subProjectId);
        service.createTask(task, subProjectId);
        return "save-task";
    }

    @GetMapping("task/{taskId}/edit")
    public String editTask(Model model, @PathVariable int taskId){
        Task task = service.getTaskFromId(taskId);
        model.addAttribute("task", task);
        return "edit-task";
    }

    @PostMapping("task/{taskId}/update")
    public String updateTask(Model model, @ModelAttribute Task task){
        service.editTask(task);
        model.addAttribute("task", task);
        return "update-task";
    }

    @PostMapping("task/{taskId}/delete")
    public String deleteTask(Model model, @PathVariable int taskId){
        model.addAttribute("projectId", service.getProjectIdByTaskId(taskId));
        Task task = service.getTaskFromId(taskId);
        model.addAttribute("task", task);
        service.deleteTask(task);

        return "delete-task";
    }
}
