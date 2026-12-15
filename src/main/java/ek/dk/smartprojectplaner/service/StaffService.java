package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.exception.NotFoundException;
import ek.dk.smartprojectplaner.model.Staff;
import ek.dk.smartprojectplaner.repository.StaffRepo;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

@Service
public class StaffService {
    private final StaffRepo staffRepo;

    public StaffService(StaffRepo staffRepo) {
        this.staffRepo = staffRepo;
    }

    public Staff getStaff(int projectId, int personId) {
        return staffRepo.getStaff(projectId, personId);
    }

    public void editStaff(Staff staff) {
        try {
            staffRepo.editStaff(staff);
        } catch (EmptyResultDataAccessException e) {
            throw new NotFoundException("Person ikke fundet");
        }

    }
}
