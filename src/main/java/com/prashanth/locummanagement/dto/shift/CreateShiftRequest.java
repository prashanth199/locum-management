package com.prashanth.locummanagement.dto.shift;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateShiftRequest {
    @NotBlank
    private String shiftName;
    private String shiftDescription;
    @NotNull
    private LocalDateTime shiftStartDateTime;
    @NotNull
    private LocalDateTime shiftEndDateTime;
    @NotNull
    @Positive
    private BigDecimal hourlyRate;
}
