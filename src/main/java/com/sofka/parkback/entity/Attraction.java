package com.sofka.parkback.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "attrations", schema = "public")
@Getter
@Setter
@NoArgsConstructor
public class Attraction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Integer ageRestriction;
    private Integer heightRestriction;
    private Boolean isActive;
    private Integer numberOfVisits;
}
