package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.exception.DatabaseOperationException;
import ek.dk.smartprojectplaner.exception.DuplicateIdException;
import ek.dk.smartprojectplaner.exception.NotFoundException;
import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.SubTask;
import ek.dk.smartprojectplaner.model.Task;
import ek.dk.smartprojectplaner.repository.SubTaskRepo;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubTaskService {
    private final SubTaskRepo repo;

    public SubTaskService(SubTaskRepo repo) {
        this.repo = repo;
    }

    public SubTask getSubTaskById(int id){
        try {
            return repo.getSubTaskById(id);
        } catch (EmptyResultDataAccessException e){
            throw new NotFoundException("Ingen delopgave med det id fundet.");
        }
    }

        public List<SubTask> getAllSubTasksByTaskId(int taskId) {
        try {
            return repo.getAllSubTasksByTaskId(taskId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen delopgaver fundet for denne opgave.");
        }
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

    public void editSubTask(SubTask subTask){
        try {
            repo.editSubTask(subTask);
        } catch (EmptyResultDataAccessException e){
            throw new NotFoundException("Delopgave ikke fundet.");
        }
    }

    public void deleteTask(SubTask subTask){
        try {
            repo.deleteSubTask(subTask);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Delopgave ikke fundet.");
        }
    }

    public List<Person> getAssignee(int subtaskId){
        try {
            return repo.getAssignee(subtaskId);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Ingen mennesker er tilknyttet opgaver.");
        }
    }
}
