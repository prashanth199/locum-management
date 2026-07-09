package com.prashanth.locummanagement.service.impl;

import com.prashanth.locummanagement.dto.shift.CreateShiftRequest;
import com.prashanth.locummanagement.dto.shift.CreateShiftResponse;
import com.prashanth.locummanagement.dto.shift.ShiftResponse;
import com.prashanth.locummanagement.dto.shift.UpdateShiftRequest;
import com.prashanth.locummanagement.entity.Facility;
import com.prashanth.locummanagement.entity.Shift;
import com.prashanth.locummanagement.entity.User;
import com.prashanth.locummanagement.entity.enums.ShiftStatus;
import com.prashanth.locummanagement.exception.BusinessException;
import com.prashanth.locummanagement.repository.FacilityRepository;
import com.prashanth.locummanagement.repository.ShiftRepository;
import com.prashanth.locummanagement.security.CustomUserDetails;
import com.prashanth.locummanagement.service.ShiftService;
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
public class ShiftServiceImpl implements ShiftService {
    private final ShiftRepository shiftRepository;
    private final FacilityRepository facilityRepository;

    @Override
    @Transactional
    public CreateShiftResponse createShift(CreateShiftRequest createShiftRequest) {

        User user = getUserFromSecurityContext();

        Facility facility = getCurrentFacility(user);
        validateShift(createShiftRequest.getShiftStartDateTime(), createShiftRequest.getShiftEndDateTime());

        Shift shift = Shift.builder()
                .shiftName(createShiftRequest.getShiftName())
                .shiftDescription(createShiftRequest.getShiftDescription())
                .shiftStartDateTime(createShiftRequest.getShiftStartDateTime())
                .shiftEndDateTime(createShiftRequest.getShiftEndDateTime())
                .shiftHourlyRate(createShiftRequest.getHourlyRate())
                .facility(facility)
                .shiftStatus(ShiftStatus.OPEN)
                .build();

        Shift savedShift = shiftRepository.save(shift);

        return CreateShiftResponse
                .builder()
                .id(savedShift.getId())
                .shiftName(savedShift.getShiftName())
                .message("Shift created successfully")
                .build();
    }

    @Override
    public ShiftResponse getShiftById(Long id) {

        Shift shift = getCurrentShift(id);

        return mapToShiftResponse(shift);
    }

    @Override
    public List<ShiftResponse> getAllShifts() {
        List<Shift> shifts = shiftRepository.findAll();

        return shifts.stream().map(this::mapToShiftResponse).toList();
    }

    @Override
    @Transactional
    public ShiftResponse updateShift(Long shiftId, UpdateShiftRequest request) {
        User user = getUserFromSecurityContext();

        Facility facility = getCurrentFacility(user);
        Shift shift = getCurrentShift(shiftId);

        validateShiftOwnership(facility, shift);
        validateShift(request.getShiftStartDateTime(), request.getShiftEndDateTime());

        shift.setShiftName(request.getShiftName());
        shift.setShiftDescription(request.getShiftDescription());
        shift.setShiftStartDateTime(request.getShiftStartDateTime());
        shift.setShiftEndDateTime(request.getShiftEndDateTime());
        shift.setShiftHourlyRate(request.getHourlyRate());

        Shift updatedShift = shiftRepository.save(shift);

        return mapToShiftResponse(updatedShift);


    }

    private static void validateShiftOwnership(Facility facility, Shift shift) {
        if(!facility.getId().equals(shift.getFacility().getId())){
            throw new BusinessException("You are not authorized to perform this action");
        }
    }

    @Override
    @Transactional
    public void deleteShift(Long id) {
        User user = getUserFromSecurityContext();
        Facility facility = getCurrentFacility(user);
        Shift shift = getCurrentShift(id);

        validateShiftOwnership(facility, shift);
        shiftRepository.delete(shift);
    }

    private @NonNull Shift getCurrentShift(Long shiftId) {
        return shiftRepository.findById(shiftId)
                .orElseThrow(() -> new BusinessException("Shift not found "));
    }

    private @NonNull Facility getCurrentFacility(User user) {
        return facilityRepository.findByUser(user)
                .orElseThrow(() -> new BusinessException("Facility not found "));
    }


    private void validateShift(LocalDateTime shiftStartDateTime, LocalDateTime shiftEndDateTime) {
        if(!shiftEndDateTime.isAfter(shiftStartDateTime)){
            throw new BusinessException("End date/time must be after start date/time");
        }
        if(shiftStartDateTime.isBefore(LocalDateTime.now())){
            throw new BusinessException("Shift date cannot be in the past");
        }

    }

    private ShiftResponse mapToShiftResponse(Shift shift) {
        return ShiftResponse.builder()
                .id(shift.getId())
                .shiftName(shift.getShiftName())
                .shiftDescription(shift.getShiftDescription())
                .shiftStartDateTime(shift.getShiftStartDateTime())
                .shiftEndDateTime(shift.getShiftEndDateTime())
                .shiftHourlyRate(shift.getShiftHourlyRate())
                .shiftStatus(shift.getShiftStatus())
                .facilityName(shift.getFacility().getFacilityName())
                .build();
    }

    private User getUserFromSecurityContext() {
        CustomUserDetails customUserDetails = (CustomUserDetails) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();

        return Objects.requireNonNull(customUserDetails).getUser();
    }
}
