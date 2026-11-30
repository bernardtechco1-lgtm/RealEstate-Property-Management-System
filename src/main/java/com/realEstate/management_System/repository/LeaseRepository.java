package com.realEstate.management_System.repository;

import com.realEstate.management_System.domain.Lease;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaseRepository extends JpaRepository<Lease, Long> {

    List<Lease> findByUnitId(Long unitId);

    List<Lease> findByTenantId(Long tenantId);
}