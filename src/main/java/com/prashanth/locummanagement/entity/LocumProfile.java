package com.prashanth.locummanagement.entity;

import com.prashanth.locummanagement.entity.enums.AvailabilityStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "locum_profiles")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class LocumProfile extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String specialization;
    private Integer experienceYears;
    @Column(nullable = false,unique = true)
    private String licenseNumber;
    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availabilityStatus;
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;


}
