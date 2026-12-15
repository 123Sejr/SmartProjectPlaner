package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.model.Person;
import ek.dk.smartprojectplaner.repository.PersonRepo;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    private final PersonRepo personRepo;

    public PersonService(PersonRepo personRepo) {
        this.personRepo = personRepo;
    }

    public Person getPersonById(int id) {
        return personRepo.getPersonById(id);
    }


    public void updatePersonName(int personId, String name) {
        personRepo.updatePersonName(personId, name);

    }
}
