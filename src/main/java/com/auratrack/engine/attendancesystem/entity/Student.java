package com.auratrack.engine.attendancesystem.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class Student extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nim", nullable = false, unique = true)
    private String nim;
    private String name;
    private String major;
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
