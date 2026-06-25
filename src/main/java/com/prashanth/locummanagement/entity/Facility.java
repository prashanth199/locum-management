package com.prashanth.locummanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "facilities")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Facility extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String facilityName;
    @Column(nullable = false)
    private String facilityAddress;
    @Column(nullable = false)
    private String facilityContact;
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

}
