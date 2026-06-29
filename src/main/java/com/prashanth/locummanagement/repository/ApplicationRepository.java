package com.prashanth.locummanagement.repository;

import com.prashanth.locummanagement.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application,Long> {
}
