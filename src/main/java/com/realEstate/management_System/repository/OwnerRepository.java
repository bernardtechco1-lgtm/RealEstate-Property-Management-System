package com.realEstate.management_System.repository;

import com.realEstate.management_System.domain.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Long> {
}