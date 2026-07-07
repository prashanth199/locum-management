package com.prashanth.locummanagement.dto.shift;

import com.prashanth.locummanagement.entity.enums.ShiftStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShiftResponse {

    private Long id;
    private String shiftName;
    private String shiftDescription;
    private LocalDateTime shiftStartDateTime;
    private LocalDateTime shiftEndDateTime;
    private BigDecimal shiftHourlyRate;
    private ShiftStatus shiftStatus;
    private String facilityName;
}
