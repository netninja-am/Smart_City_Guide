package com.smartcity.smartcityguide.config;

import com.smartcity.smartcityguide.model.Role;
import com.smartcity.smartcityguide.model.User;
import com.smartcity.smartcityguide.repository.RoleRepository;
import com.smartcity.smartcityguide.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AdminUserInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        // Guarantee Role Existence
        Role adminRole = roleRepository.findByName("ROLE_ADMIN").orElseGet(() -> {
            Role role = new Role("ROLE_ADMIN");
            return roleRepository.save(role);
        });

        roleRepository.findByName("ROLE_USER").orElseGet(() -> {
            Role role = new Role("ROLE_USER");
            return roleRepository.save(role);
        });

        // Ensure admin account exists and is usable
        User admin = userRepository.findByEmail("admin@smartcity.com").orElse(null);
        if (admin == null) {
            admin = new User();
            admin.setEmail("admin@smartcity.com");
            admin.setName("Admin User");
            admin.setPassword(passwordEncoder.encode("password"));
            admin.setEnabled(true);
            admin.setRole(adminRole);
            userRepository.save(admin);
        } else if (!admin.getRole().getName().equals("ROLE_ADMIN")) {
            // Fix role if somehow changed
            admin.setRole(adminRole);
            userRepository.save(admin);
        }
    }
}
