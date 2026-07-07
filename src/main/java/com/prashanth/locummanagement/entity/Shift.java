package com.prashanth.locummanagement.entity;

import com.prashanth.locummanagement.entity.enums.ShiftStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "shifts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Shift extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String shiftName;
    private String shiftDescription;
    private LocalDateTime shiftStartDateTime;
    private LocalDateTime shiftEndDateTime;
    private BigDecimal shiftHourlyRate;
    @Enumerated(EnumType.STRING)
    private ShiftStatus shiftStatus;
    @ManyToOne
    @JoinColumn(name = "facility_id")
    private Facility facility;

}
