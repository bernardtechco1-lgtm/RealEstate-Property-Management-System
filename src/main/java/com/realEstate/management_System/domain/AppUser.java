package com.realEstate.management_System.domain;

import com.realEstate.management_System.domain.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;


    @Column(nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    public AppUser(boolean enabled, Role role, String fullName, String passwordHash, String email, Long id) {
        this.enabled = enabled;
        this.role = role;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.email = email;
        this.id = id;
    }

    public AppUser(){

    }


    @OneToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    public Tenant getTenant() { return tenant; }
    public void setTenant(Tenant tenant) { this.tenant = tenant; }



    @OneToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    public Owner getOwner() { return owner; }
    public void setOwner(Owner owner) { this.owner = owner; }

    private boolean enabled = true;
}