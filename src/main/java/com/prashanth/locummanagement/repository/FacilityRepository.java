package com.prashanth.locummanagement.repository;

import com.prashanth.locummanagement.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepository extends JpaRepository<Facility,Long> {
}
