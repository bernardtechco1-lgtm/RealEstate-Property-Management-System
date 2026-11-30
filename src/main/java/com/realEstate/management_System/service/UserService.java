package com.realEstate.management_System.service;

import com.realEstate.management_System.domain.AppUser;
import com.realEstate.management_System.domain.Owner;
import com.realEstate.management_System.domain.Tenant;
import com.realEstate.management_System.domain.enums.Role;
import com.realEstate.management_System.repository.AppUserRepository;
import com.realEstate.management_System.repository.OwnerRepository;
import com.realEstate.management_System.repository.TenantRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final AppUserRepository appUserRepository;
    private final OwnerRepository ownerRepository;
    private final TenantRepository tenantRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(AppUserRepository appUserRepository,
                       OwnerRepository ownerRepository,
                       TenantRepository tenantRepository,
                       PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.ownerRepository = ownerRepository;
        this.tenantRepository = tenantRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AppUser register(String fullName, String email, String password, Role role) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name is required.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters.");
        }
        if (role == null) {
            throw new IllegalArgumentException("Choose a role.");
        }
        if (appUserRepository.existsByEmail(email.trim())) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }

        AppUser user = new AppUser();
        user.setFullName(fullName.trim());
        user.setEmail(email.trim());
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole(role);
        user.setEnabled(true);

        if (role == Role.OWNER) {
            Owner owner = new Owner();
            owner.setName(fullName.trim());
            owner.setEmail(email.trim());
            user.setOwner(ownerRepository.save(owner));
        } else {
            Tenant tenant = new Tenant();
            tenant.setFullName(fullName.trim());
            tenant.setEmail(email.trim());
            user.setTenant(tenantRepository.save(tenant));
        }

        return appUserRepository.save(user);
    }
}