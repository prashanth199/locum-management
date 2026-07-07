package com.prashanth.locummanagement.dto.shift;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateShiftResponse {
    private Long id;
    private String shiftName;
    private String message;
}
