package com.heapsteep.cab.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cab")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cab {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "driver_name", nullable = false)
    private String driverName;

    @Enumerated(EnumType.STRING)
    @Column(name = "cab_type", nullable = false)
    private CabType cabType;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private Boolean available;
}
