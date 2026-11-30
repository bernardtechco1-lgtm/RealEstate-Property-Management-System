package com.realEstate.management_System.service;

import com.realEstate.management_System.domain.Owner;
import com.realEstate.management_System.domain.Property;
import com.realEstate.management_System.repository.PropertyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final OwnerService ownerService;

    public PropertyService(PropertyRepository propertyRepository, OwnerService ownerService) {
        this.propertyRepository = propertyRepository;
        this.ownerService = ownerService;
    }

    public List<Property> findAll() {
        return propertyRepository.findAll();
    }

    public List<Property> findByOwnerId(Long ownerId) {
        return propertyRepository.findByOwnerId(ownerId);
    }

    public Property findById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Property " + id + " not found"));
    }

    public Property save(Property property) {
        Owner owner = ownerService.findById(property.getOwner().getId());
        property.setOwner(owner);
        return propertyRepository.save(property);
    }

    public void delete(Long id) {
        propertyRepository.deleteById(id);
    }
}