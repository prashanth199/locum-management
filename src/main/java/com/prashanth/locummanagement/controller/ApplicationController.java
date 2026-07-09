package com.prashanth.locummanagement.controller;

import com.prashanth.locummanagement.dto.application.ApplicationResponse;
import com.prashanth.locummanagement.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping("/apply/{shiftId}")
    public ResponseEntity<ApplicationResponse> applyForShift(@PathVariable Long shiftId) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(applicationService.applyForShift(shiftId));
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> getAllApplications() {
        return ResponseEntity.ok(applicationService.getApplications());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationResponse> getApplicationsByLocumProfile(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.getApplicationById(id));
    }

}
