package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.exception.DatabaseOperationException;
import ek.dk.smartprojectplaner.exception.DuplicateIdException;
import ek.dk.smartprojectplaner.exception.NotFoundException;
import ek.dk.smartprojectplaner.model.*;
import ek.dk.smartprojectplaner.repository.TaskRepo;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepo repo;

    public TaskService(TaskRepo repo) {
        this.repo = repo;
    }

    public Task getTaskFromId(int id) {
        try {
            return repo.getTaskFromId(id);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen opgave med det id fundet.");
        }
    }

    public List<Task> getAllTasksOfSubProject(int subProjectId) {
        return repo.getAllTasksOfSubProject(subProjectId);
    }

    public List<Task> getAllTasksOfProject(int projectId) {
        return repo.getAllTasksOfProject(projectId);
    }

    public void createTask(Task task, int subProjectId) {
        try {
            repo.createTask(task, subProjectId);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateIdException("Data-fejl ved oprettelse af opgave. Typisk er fejlen, at id'et allerede eksisterer.", e);
        } catch (DataAccessException e) {
            throw new DatabaseOperationException("Access-fejl. Opgave kunne ikke oprettes", e) {
            };
        }
    }

    // catcher fejlen hvis task ikke eksisterer
    public void editTask(Task task) {
        try {
            repo.editTask(task);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Opgave ikke fundet.");
        }
    }

    // catcher fejlen hvis task ikke eksisterer
    public void deleteTask(Task task) {
        try {
            repo.deleteTask(task);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Opgave ikke fundet.");
        }
    }

    public List<Person> getAssignee(int taskId) {
        try {
            return repo.getAssignee(taskId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen mennesker er tilknyttet opgaver.");
        }
    }

    public int getProjectIdByTaskId(int taskId) {
        try {
            return repo.getProjectIdByTaskId(taskId);
        } catch (NullPointerException e) {
            throw new NotFoundException("Problem med konvertering fra Integer til int når int er null");
        }
    }

    public List<Staff> getStaffFromProject(int projectId) {
        try {
            return repo.getStaffFromProject(projectId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen mennesker er tilknyttet opgaver.");
        }
    }

    public void addStaffToTaskAssignee(TaskAssignee taskAssignee) {
        try {
            repo.addStaffToTaskAssignee(taskAssignee);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Task assignee blev ikke fundet");
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateIdException("Task assignee med id: " + taskAssignee.getPersonId() + " er allerede tilføjet.", e);
        }
    }

    public void removeStaffFromTaskAssignee(TaskAssignee taskAssignee) {
        try {
            repo.removeStaffFromTaskAssignee(taskAssignee);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Task assignee blev ikke fundet");
        }
    }
}
