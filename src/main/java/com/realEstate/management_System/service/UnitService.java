package com.realEstate.management_System.service;

import com.realEstate.management_System.domain.Property;
import com.realEstate.management_System.domain.Unit;
import com.realEstate.management_System.repository.UnitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UnitService {

    private final UnitRepository unitRepository;
    private final PropertyService propertyService;

    public UnitService(UnitRepository unitRepository, PropertyService propertyService) {
        this.unitRepository = unitRepository;
        this.propertyService = propertyService;
    }

    public List<Unit> findAll() {
        return unitRepository.findAll();
    }

    public List<Unit> findByPropertyId(Long propertyId) {
        return unitRepository.findByPropertyId(propertyId);
    }

    public Unit findById(Long id) {
        return unitRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unit " + id + " not found"));
    }

    public Unit save(Unit unit) {
        Property property = propertyService.findById(unit.getProperty().getId());
        unit.setProperty(property);
        return unitRepository.save(unit);
    }

    public void delete(Long id) {
        unitRepository.deleteById(id);
    }
}