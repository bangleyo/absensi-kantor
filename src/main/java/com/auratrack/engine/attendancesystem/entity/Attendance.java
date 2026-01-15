package com.auratrack.engine.attendancesystem.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "attendances", uniqueConstraints = @UniqueConstraint(columnNames = {"class_session_id", "student_nim"}))
@Getter
@Setter
@NoArgsConstructor
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private ClassSession classSession;

    @ManyToOne
    @JoinColumn(name = "student_nim", referencedColumnName = "nim")
    private Student student;

    private LocalDateTime timestamp;
    private Double latitude;
    private Double longitude;
    private Boolean valid;
}
