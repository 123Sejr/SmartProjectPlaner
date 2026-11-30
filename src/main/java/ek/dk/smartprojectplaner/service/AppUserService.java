package ek.dk.smartprojectplaner.service;

import ek.dk.smartprojectplaner.model.AppUser;
import ek.dk.smartprojectplaner.repository.AppUserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserService {
    private final AppUserRepo repo;

    public AppUserService(AppUserRepo repo) {
        this.repo = repo;
    }

    public List<AppUser> getAllPostProducers() {

            return repo.getAllPostProducers();
    }
}
