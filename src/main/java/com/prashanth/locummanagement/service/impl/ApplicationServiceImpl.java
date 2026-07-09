package com.prashanth.locummanagement.service.impl;

import com.prashanth.locummanagement.dto.application.ApplicationResponse;
import com.prashanth.locummanagement.entity.*;
import com.prashanth.locummanagement.entity.enums.ApplicationStatus;
import com.prashanth.locummanagement.entity.enums.ShiftStatus;
import com.prashanth.locummanagement.exception.BusinessException;
import com.prashanth.locummanagement.repository.ApplicationRepository;
import com.prashanth.locummanagement.repository.FacilityRepository;
import com.prashanth.locummanagement.repository.LocumProfileRepository;
import com.prashanth.locummanagement.repository.ShiftRepository;
import com.prashanth.locummanagement.security.CustomUserDetails;
import com.prashanth.locummanagement.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final LocumProfileRepository locumProfileRepository;
    private final ShiftRepository shiftRepository;
    private final ApplicationRepository applicationRepository;
    private final FacilityRepository facilityRepository;

    @Override
    @Transactional
    public ApplicationResponse applyForShift(Long shiftId) {
        User user = getUserFromSecurityContext();
        LocumProfile locumProfile = getCurrentLocumProfile(user);
        Shift shift = getCurrentShift(shiftId);

        validateShiftIsOpen(shift);
        validateNotAlreadyApplied(shift, locumProfile);

        Application application = Application.builder()
                .appliedAt(LocalDateTime.now())
                .status(ApplicationStatus.PENDING)
                .locumProfile(locumProfile)
                .shift(shift)
                .build();
        Application savedApplication = applicationRepository.save(application);

        return mapToApplicationResponse(savedApplication);
    }

    private ApplicationResponse mapToApplicationResponse(Application application) {
        return ApplicationResponse.builder()
                .applicationId(application.getId())
                .appliedOn(application.getAppliedAt())
                .applicationStatus(application.getStatus())
                .shiftId(application.getShift().getId())
                .shiftName(application.getShift().getShiftName())
                .facilityName(application.getShift().getFacility().getFacilityName())
                .build();
    }

    @Override
    public List<ApplicationResponse> getApplications() {
        User user = getUserFromSecurityContext();
        LocumProfile locumProfile = getCurrentLocumProfile(user);
        List<Application> applications = applicationRepository.findByLocumProfile(locumProfile);

        return applications.stream().map(this::mapToApplicationResponse).toList();

    }

    @Override
    public ApplicationResponse getApplicationById(Long applicationId) {
        User user = getUserFromSecurityContext();
        LocumProfile locumProfile = getCurrentLocumProfile(user);
        Application application = applicationRepository.findByIdAndLocumProfile(applicationId, locumProfile)
                .orElseThrow(() -> new BusinessException("Application not found"));

        return mapToApplicationResponse(application);
    }

    @Override
    public List<ApplicationResponse> getApplicationsByShift(Long shiftId) {
        User user = getUserFromSecurityContext();
        Facility facility = getCurrentFacility(user);
        Shift shift = getCurrentShift(shiftId);
        validateShiftOwnership(shift, facility);
        List<Application> applications = applicationRepository.findByShift(shift);


        return applications.stream().map(this::mapToApplicationResponse).toList();
    }

    private static void validateShiftOwnership(Shift shift, Facility facility) {
        if(!shift.getFacility().getId().equals(facility.getId())){
            throw new BusinessException("You are not authorized to perform this action");
        }
    }

    private @NonNull Facility getCurrentFacility(User user) {
        return facilityRepository.findByUser(user)
                .orElseThrow(() -> new BusinessException("Facility not found "));
    }

    private @NonNull Shift getCurrentShift(Long shiftId) {
        return shiftRepository.findById(shiftId)
                .orElseThrow(() -> new BusinessException("Shift not found"));
    }

    private @NonNull LocumProfile getCurrentLocumProfile(User user) {
        return locumProfileRepository.findByUser(user)
                .orElseThrow(() -> new BusinessException("Locum profile not found"));
    }

    private void validateNotAlreadyApplied(Shift shift, LocumProfile locumProfile) {
        if(applicationRepository.existsByShiftAndLocumProfile(shift, locumProfile)){
            throw  new BusinessException("You have already applied for this shift");
        }
    }

    private static void validateShiftIsOpen(Shift shift) {
        if(shift.getShiftStatus() != ShiftStatus.OPEN){
            throw new BusinessException("Applications are only allowed for open shifts");
        }
    }

    private User getUserFromSecurityContext() {
        CustomUserDetails customUserDetails = (CustomUserDetails) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();

        return Objects.requireNonNull(customUserDetails).getUser();
    }
}
