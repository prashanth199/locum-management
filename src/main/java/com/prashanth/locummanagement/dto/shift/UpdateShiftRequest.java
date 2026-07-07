package com.prashanth.locummanagement.dto.shift;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateShiftRequest {

    private String shiftName;
    private String shiftDescription;
    private LocalDateTime shiftStartDateTime;
    private LocalDateTime shiftEndDateTime;
    private BigDecimal hourlyRate;
}
