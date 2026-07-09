package com.prashanth.locummanagement.dto.application;

import com.prashanth.locummanagement.entity.enums.ApplicationStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicationResponse {

    private Long applicationId;
    private LocalDateTime appliedOn;
    private ApplicationStatus applicationStatus;
    private Long shiftId;
    private String shiftName;
    private String facilityName;

}
