package com.prashanth.locummanagement.repository;

import com.prashanth.locummanagement.entity.Application;
import com.prashanth.locummanagement.entity.LocumProfile;
import com.prashanth.locummanagement.entity.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application,Long> {

    boolean existsByShiftAndLocumProfile(Shift shift, LocumProfile locumProfile);

    List<Application> findByLocumProfile(LocumProfile locumProfile);

    Optional<Application> findByIdAndLocumProfile(Long id, LocumProfile locumProfile);

    List<Application> findByShift(Shift shift);
}
