package com.prashanth.locummanagement.service;

import com.prashanth.locummanagement.dto.application.ApplicationResponse;

import java.util.List;

public interface ApplicationService {

    ApplicationResponse applyForShift(Long shiftId);

    List<ApplicationResponse> getApplications();

    ApplicationResponse getApplicationById(Long applicationId);

    List<ApplicationResponse> getApplicationsByShift(Long shiftId);
}
