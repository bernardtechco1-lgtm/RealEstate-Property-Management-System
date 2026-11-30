package com.realEstate.management_System.repository;

import com.realEstate.management_System.domain.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<Tenant, Long> {
}