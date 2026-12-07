package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.model.Project;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.repository.ProjectRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class Calculator {

    private final ProjectRepo repo;

    public Calculator (ProjectRepo repo) {
        this.repo = repo;
    }

    // henter en person, der er medlem af et bestemt projects staff (et Staff object). Burde måske ligger i ProjectService i stedet.
    public Staff getStaffMemberByProject(int projectId, int personId) {
        return repo.getStaffMemberByProject(projectId, personId);
    }

    // henter en liste af det fulde staff på et bestemt project. Burde måske ligge i ProjectService i stedet.
    public List<Staff> getAllStaffOnProjectById(int projectId){
        return repo.getAllStaffOnProjectById(projectId);
    }

    public double calculateTotalWorkingHoursPerPerson(int projectId, int personId) {
        Staff staffMember = getStaffMemberByProject(projectId, personId);

        return staffMember.getWeeksHired() * staffMember.getWorkHours();
    }

    // Kalder calculateTotalWorkingHoursPerPerson for hvert staffmember på et projekt og lægger dem sammen.
    public double calculateTotalWorkingHoursPerProject(int projectId) {
        List<Staff> fullStaff = getAllStaffOnProjectById(projectId);

        double hours = 0;

        for (Staff staff : fullStaff){
            hours += calculateTotalWorkingHoursPerPerson(projectId, staff.getPerson_id());
        }

        return hours;
    }

    public double calculateRequiredWorkingHoursPerPerson(Staff staff) {
        Project project = repo.getProjectById(staff.getProject_id());

        double result = 0;
        if (staff.getRole().equals("Klippeassistent")) {
            result = project.getRawMaterial() * 2;
        } else if (staff.getRole().equals("Klipper")) {
            result = project.getRawMaterial() * 4;
        }
        return result;
    }

    public double calculateRemainingWorkingHours(Staff staff) {

        return calculateTotalWorkingHoursPerPerson(staff.getProject_id(), staff.getPerson_id()) - calculateRequiredWorkingHoursPerPerson(staff);

    }
}
