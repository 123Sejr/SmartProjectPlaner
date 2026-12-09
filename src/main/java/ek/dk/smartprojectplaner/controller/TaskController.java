package ek.dk.smartprojectplaner.controller;

import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.model.TaskAssignee;
import ek.dk.smartprojectplaner.service.SubProjectService;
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
    private final SubProjectService subProjectService;

    public TaskController(TaskService service, SubTaskService subTaskService, SubProjectService subProjectService) {
        this.service = service;
        this.subTaskService = subTaskService;
        this.subProjectService = subProjectService;
    }

    @GetMapping("task/{taskId}")
    public String showTask(Model model, @PathVariable int taskId){
        Task task = service.getTaskFromId(taskId);
        model.addAttribute(task);
        List<SubTask> subTasks = subTaskService.getAllSubTasksByTaskId(taskId);
        model.addAttribute("subTasks", subTasks);
        model.addAttribute("assignee", service.getAssignee(taskId));
        //Skal tilføje projectId her, da den skal bruges til "/{projectId}/add-staff-to-task-assignee"
        model.addAttribute("projectId", service.getProjectIdByTaskId(taskId));
        return "show-task";
    }

    @GetMapping("{subProjectId}/create-task")
    public String createTask(Model model, @PathVariable int subProjectId){
        model.addAttribute("subProjectId", subProjectId);
        // find navnet på subproject og tilføj også det til modelen
        return "create-task";
    }

    // virker ikke, da den ikke kan få fat i nogle id
    @PostMapping("{subProjectId}/save-task")
    public String saveTask(Model model, @PathVariable int subProjectId, @ModelAttribute Task task){
        model.addAttribute("task", task);
        model.addAttribute("projectId", subProjectService.getProjectIdBySubProjectId(task.getSubProjectId()));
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

    //GET-endpoint, der tilføjer project staff til en bestemt task/opgave
    //Returnere html siden "add-staff-to-task-assignee"
    @GetMapping("/{taskId}/add-staff-to-task-assignee")
    public String addStaffToTaskAssignee(@PathVariable int taskId, Model model) {
        int projectId = service.getProjectIdByTaskId(taskId);
        model.addAttribute("projectId", projectId);
        model.addAttribute("taskId", taskId);
        model.addAttribute("staff", service.getStaffFromProject(projectId));
        return "add-staff-to-task-assignee";
    }

    //POST-endpoint, der gemmer staff som en task_assignee
    //Returnere html siden "save-staff-to-task-assignee"
    @PostMapping("/{taskId}/save-staff-to-task-assignee")
    public String saveStaffToTaskAssignee(@PathVariable int taskId, Model model, @ModelAttribute TaskAssignee taskAssignee) {
        model.addAttribute("projectId", service.getProjectIdByTaskId(taskId));
        model.addAttribute("taskAssignee", taskAssignee);
        service.addStaffToTaskAssignee(taskAssignee);
        return "save-staff-to-task-assignee";
    }

    //GET-endpoint, der fjerner en staff fra task assignee
    //Returnere html siden "remove-staff-from-task-assignee"
    @GetMapping("/{taskId}/remove-staff-from-task-assignee")
    public String removeStaffFromTaskAssignee(@PathVariable int taskId, Model model) {
        model.addAttribute("taskAssignee", service.getAssignee(taskId));
        model.addAttribute("taskId", taskId);
        return "remove-staff-from-task-assignee";
    }

    //POST-endpoint, der gemmer den nye liste af task assignee
    //Returnere html siden "removed-from-task-assignee"
    @PostMapping("/{taskId}/remove-staff-from-task-assignee")
    public String updateTaskAssignee(@PathVariable int taskId, Model model, @ModelAttribute TaskAssignee taskAssignee) {
        model.addAttribute("taskAssignee", taskAssignee);
        service.removeStaffFromTaskAssignee(taskAssignee);
        return "removed-from-task-assignee";
    }

}
