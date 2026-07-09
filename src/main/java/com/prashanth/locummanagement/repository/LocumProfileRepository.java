package com.prashanth.locummanagement.repository;

import com.prashanth.locummanagement.entity.LocumProfile;
import com.prashanth.locummanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocumProfileRepository extends JpaRepository<LocumProfile,Long> {
    Optional<LocumProfile> findByUser(User user);

}
