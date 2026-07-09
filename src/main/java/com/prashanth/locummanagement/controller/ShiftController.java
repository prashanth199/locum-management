package com.prashanth.locummanagement.controller;

import com.prashanth.locummanagement.dto.application.ApplicationResponse;
import com.prashanth.locummanagement.dto.shift.CreateShiftRequest;
import com.prashanth.locummanagement.dto.shift.CreateShiftResponse;
import com.prashanth.locummanagement.dto.shift.ShiftResponse;
import com.prashanth.locummanagement.dto.shift.UpdateShiftRequest;
import com.prashanth.locummanagement.service.ApplicationService;
import com.prashanth.locummanagement.service.ShiftService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/shifts")
@RequiredArgsConstructor
public class ShiftController {
    private final ShiftService shiftService;
    private final ApplicationService applicationService;

    @PostMapping
    public ResponseEntity<CreateShiftResponse> createShift(@Valid @RequestBody CreateShiftRequest createShiftRequest) {
        CreateShiftResponse createShiftResponse = shiftService.createShift(createShiftRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createShiftResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShiftResponse> getShiftById(@PathVariable Long id) {
        return ResponseEntity.ok(shiftService.getShiftById(id));
    }
    @GetMapping
    public ResponseEntity<List<ShiftResponse>> getAllShifts() {
        return ResponseEntity.ok(shiftService.getAllShifts());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShiftResponse> updateShift(@PathVariable Long id, @Valid @RequestBody UpdateShiftRequest updateShiftRequest) {
        return ResponseEntity.ok(shiftService.updateShift(id,updateShiftRequest));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShift(@PathVariable Long id) {
        shiftService.deleteShift(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/{shiftId}/applications")
    public ResponseEntity<List<ApplicationResponse>> getApplicationsByShift(@PathVariable Long shiftId) {
        return ResponseEntity.ok(applicationService.getApplicationsByShift(shiftId));
    }


}
