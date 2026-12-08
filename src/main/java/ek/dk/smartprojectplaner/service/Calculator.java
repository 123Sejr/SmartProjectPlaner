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

    public double calculateTotalWorkingHoursPerPerson(Staff staff) {
        return staff.getWeeksHired() * staff.getWorkHours();
    }

    // Kalder calculateTotalWorkingHoursPerPerson for hvert staffmember på et projekt og lægger dem sammen.
    public double calculateTotalWorkingHoursPerProject(int projectId) {
        List<Staff> fullStaff = getAllStaffOnProjectById(projectId);

        double hours = 0;

        for (Staff staff : fullStaff){
            hours += calculateTotalWorkingHoursPerPerson(staff);
        }

        return hours;
    }

    public double calculateRequiredWorkingHoursPerPerson(Staff staff) {
        Project project = repo.getProjectById(staff.getProject_id());

        double result = 0;
        if (staff.getRole().equals("Klippeassistent")) {
            result = project.getRawMaterial() * 2;
        } else if (staff.getRole().equals("Klipper")) { // 1 times råmateriale = 4 timers arbejde krævet
            result = project.getRawMaterial() * 4;
        }
        return result;
    }

    public double calculateRemainingWorkingHours(Staff staff) {

        return calculateTotalWorkingHoursPerPerson(staff) - calculateRequiredWorkingHoursPerPerson(staff);

    }

    public double calculateWorkingHourCapacity(Staff staff) {
        // henter det totale antal timer, en freelancer er hyret til arbejde på et bestemt projekt
        double hoursHired = calculateTotalWorkingHoursPerPerson(staff);

        // henter det antal timer, en freelancer skal bruge for at nå alt arbejdet ud fra mængden af rawMaterial
        double hoursRequired = calculateRequiredWorkingHoursPerPerson(staff);

        // udregner hvor stor en procentdel af arbejdstimer, der er hyret arbejdskraft til
        return (hoursRequired / hoursHired) * 100;
    }
}
