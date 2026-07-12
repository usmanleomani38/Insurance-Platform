package com.example.InsurancePlatform.commonutil;

import com.example.InsurancePlatform.user.model.User;
import com.example.InsurancePlatform.user.repo.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class Methods {

    private Methods() {}
    private static UserRepo userRepo;

    @Autowired
    public void setUserRepo(UserRepo userRepo) {
        Methods.userRepo = userRepo;
    }

    public static User getCurrentUser() {

        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String userEmail = (principal instanceof UserDetails)
                ? ((UserDetails) principal).getUsername()
                : principal.toString();

        return userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new EntityNotFoundException("User not found."));
    }

    public static String getCurrentUserEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
