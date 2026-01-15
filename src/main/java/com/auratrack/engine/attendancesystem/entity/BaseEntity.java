package com.auratrack.engine.attendancesystem.entity;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass
public class BaseEntity {
    private boolean isActive = true;
    private String createdBy = "Attendances System Server";
    private LocalDateTime createdAt = LocalDateTime.now();
    private String modifiedBy = "Attendances System Server";
    private LocalDateTime modifiedAt = LocalDateTime.now();
    private LocalDateTime deletedAt = null;
    private String deletedBy = null;

    @PreUpdate
    protected void onUpdate() {
        modifiedAt = LocalDateTime.now();
    }
}
