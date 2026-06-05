package com.example.usermanagement.config;
import com.example.usermanagement.entity.*;
import com.example.usermanagement.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

	@Bean
	CommandLineRunner load(RoleRepository repo) {
	    return args -> {

	        if (repo.findByName("ROLE_ADMIN").isEmpty()) {
	            Role admin = new Role();
	            admin.setName("ROLE_ADMIN");
	            repo.save(admin);
	        }

	        if (repo.findByName("ROLE_MANAGER").isEmpty()) {
	            Role manager = new Role();
	            manager.setName("ROLE_MANAGER");
	            repo.save(manager);
	        }

	        if (repo.findByName("ROLE_USER").isEmpty()) {
	            Role user = new Role();
	            user.setName("ROLE_USER");
	            repo.save(user);
	        }
	    };
	}
	}
    
