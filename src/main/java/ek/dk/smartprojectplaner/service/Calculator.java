package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.repository.ProjectRepo;
import org.springframework.stereotype.Service;

@Service
public class Calculator {

    private final ProjectRepo repo;

    public Calculator (ProjectRepo repo) {
        this.repo = repo;
    }

    public Staff getPersonAssignmentByProject(int projectId, int personId) {
        return repo.getPersonAssignmentByProject(projectId, personId);
    }

    public double calculateTotalWorkingHoursPerPerson(int projectId, int personId) {
        Staff staff = getPersonAssignmentByProject(projectId, personId);

        return staff.getWeeksHired() * staff.getWorkHours();

    }

    public double calculateRequiredWorkingHoursPerPerson(Staff staff, int id) {
        Project project = repo.getProjectById(id);

        double result = 0;
        if (staff.getRole().equals("Klippeassistent")) {
            result = project.getRawMaterial() * 2;
        } else if (staff.getRole().equals("Klipper")) {
            result = project.getRawMaterial() * 4;
        }
        return result;
    }

    public double calculateRemainingWorkingHours(Staff staff, int id) {

        return calculateTotalWorkingHoursPerPerson(id, staff.getPerson_id()) - calculateRequiredWorkingHoursPerPerson(staff, id);

    }




}
