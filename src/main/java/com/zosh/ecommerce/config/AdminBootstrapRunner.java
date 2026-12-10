package com.zosh.ecommerce.config;

import com.zosh.ecommerce.repository.AdminRepo;
import com.zosh.ecommerce.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "app.bootstrap-admin",name = "enabled",havingValue = "true")
public class AdminBootstrapRunner implements CommandLineRunner {
    private static  final Logger log =LoggerFactory.getLogger(AdminBootstrapRunner.class);
    private final AdminRepo adminRepo;
    private final AdminService adminService;
    @Value("${BOOTSTRAP_ADMIN_EMAIL}")
    private String email;
    @Value("${BOOTSTRAP_ADMIN_PASSWORD}")
    private String password;
    @Value("${BOOTSTRAP_ADMIN_FIRST_NAME}")
    private String firstName;
    @Value("${BOOTSTRAP_ADMIN_LAST_NAME}")
    private String lastName;

    @Override
    public void run(String... args) throws Exception {
        if(adminRepo.existsByEmail(email)){
            log.info("Admin already exist");
            return;
        }
        adminService.createInitialAdmin(firstName,lastName,email,password);
        log.info("Initial admin created successfully");
    }
}
