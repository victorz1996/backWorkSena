package com.sofka.parkback.entity;

import jakarta.persistence.*;
import lombok.*;


@Setter
@Entity
@Getter
@NoArgsConstructor
@Table(name = "client", schema = "public")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String numberId;
    private Long phone;
    private String email;
    private Integer height;
    private Integer age;
    private String parent;
    private Integer numberOfTickets;
    private Integer numberOfVisits;
    private Boolean isActive;
}
