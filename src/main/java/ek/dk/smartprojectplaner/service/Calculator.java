package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.repository.ProjectRepo;
import org.springframework.stereotype.Service;

@Service
public class Calculator {

    private final ProjectRepo repo;

    public Calculator (ProjectRepo repo) {
        this.repo = repo;
    }

    public Person getPersonAssignmentByProject(int projectId, int personId) {
        return repo.getPersonAssignmentByProject(projectId, personId);
    }

    public double calculateTotalWorkingHoursPerPerson(int projectId, int personId) {
        Person person = getPersonAssignmentByProject(projectId, personId);

        return person.getWeeksHired() * person.getWorkHours();

    }

    public double calculateRequiredWorkingHoursPerPerson(Person person, int id) {
        Project project = repo.getProjectById(id);

        double result = 0;
        if (person.getRole().equals("Klippeassistent")) {
            result = project.getRawMaterial() * 2;
        } else if (person.getRole().equals("Klipper")) {
            result = project.getRawMaterial() * 4;
        }
        return result;
    }

    public double calculateRemainingWorkingHours(Person person, int id) {

        return calculateTotalWorkingHoursPerPerson(id, person.getId()) - calculateRequiredWorkingHoursPerPerson(person, id);

    }




}
