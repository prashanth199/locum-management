package com.prashanth.locummanagement.repository;

import com.prashanth.locummanagement.entity.Facility;
import com.prashanth.locummanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FacilityRepository extends JpaRepository<Facility,Long> {

    Optional<Facility> findByUser(User user);
}
