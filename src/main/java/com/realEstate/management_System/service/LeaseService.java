package com.realEstate.management_System.service;

import com.realEstate.management_System.domain.Lease;
import com.realEstate.management_System.domain.Tenant;
import com.realEstate.management_System.domain.Unit;
import com.realEstate.management_System.repository.LeaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaseService {

    private final LeaseRepository leaseRepository;
    private final UnitService unitService;
    private final TenantService tenantService;

    public LeaseService(LeaseRepository leaseRepository,
                        UnitService unitService,
                        TenantService tenantService) {
        this.leaseRepository = leaseRepository;
        this.unitService = unitService;
        this.tenantService = tenantService;
    }

    public List<Lease> findAll() {
        return leaseRepository.findAll();
    }

    public List<Lease> findByUnitId(Long unitId) {
        return leaseRepository.findByUnitId(unitId);
    }

    public List<Lease> findByTenantId(Long tenantId) {
        return leaseRepository.findByTenantId(tenantId);
    }

    public Lease findById(Long id) {
        return leaseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Lease " + id + " not found"));
    }

    public Lease save(Lease lease) {
        Unit unit = unitService.findById(lease.getUnit().getId());
        Tenant tenant = tenantService.findById(lease.getTenant().getId());
        lease.setUnit(unit);
        lease.setTenant(tenant);
        return leaseRepository.save(lease);
    }

    public void delete(Long id) {
        leaseRepository.deleteById(id);
    }
}