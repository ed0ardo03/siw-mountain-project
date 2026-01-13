package it.uniroma3.siw.siw_montain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import it.uniroma3.siw.siw_montain.model.*;
import it.uniroma3.siw.siw_montain.repository.*;

@Component
public class InitDataLoader implements CommandLineRunner {

    @Autowired private MountainRepository mountainRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private CategoryRepository categoryRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
        }

        if (categoryRepository.count() == 0) {
            Category c1 = new Category(); c1.setName("Alpi");
            Category c2 = new Category(); c2.setName("Appennini");
            Category c3 = new Category(); c3.setName("Dolomiti");
            categoryRepository.save(c1);
            categoryRepository.save(c2);
            categoryRepository.save(c3);
        }
    }
}