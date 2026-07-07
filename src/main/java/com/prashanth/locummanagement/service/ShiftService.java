package com.prashanth.locummanagement.service;

import com.prashanth.locummanagement.dto.shift.CreateShiftRequest;
import com.prashanth.locummanagement.dto.shift.CreateShiftResponse;
import com.prashanth.locummanagement.dto.shift.ShiftResponse;
import com.prashanth.locummanagement.dto.shift.UpdateShiftRequest;

import java.util.List;

public interface ShiftService {

    CreateShiftResponse createShift(CreateShiftRequest createShiftRequest);

    ShiftResponse getShiftById(Long id);

    List<ShiftResponse> getAllShifts();

    ShiftResponse updateShift(Long shiftId, UpdateShiftRequest request);

    void deleteShift(Long id);
}
