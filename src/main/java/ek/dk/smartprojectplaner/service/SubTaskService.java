package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.exception.DatabaseOperationException;
import ek.dk.smartprojectplaner.exception.DuplicateIdException;
import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.repository.SubTaskRepo;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubTaskService {
    private final SubTaskRepo repo;

    public SubTaskService(SubTaskRepo repo) {
        this.repo = repo;
    }

    public List<SubTask> getAllSubTasksByTaskId(int taskId) {
        return repo.getAllSubTasksByTaskId(taskId);
    }

    public void createSubTask(SubTask subTask, int taskId) {
        try {
            repo.createSubTask(subTask, taskId);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateIdException("Id: " + subTask.getId() + " eksisterer allerede.", e);
        } catch (DataAccessException e) {
            throw new DatabaseOperationException("Delopgaven kunne ikke oprettes.", e);
        }
    }
}
