package com.auratrack.engine.attendancesystem.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_attendances")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class DailyAttendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_code", referencedColumnName = "employee_code", nullable = false)
    private Employee employee;

    private LocalDate attendanceDate;

    private LocalDateTime clockInTime;

    private Double clockInLatitude;

    private Double clockInLongitude;

    private String clockInQrToken;

    private LocalDateTime clockOutTime;

    private Double clockOutLatitude;

    private Double clockOutLongitude;

    private String clockOutQrToken;

    private String notes;
}
