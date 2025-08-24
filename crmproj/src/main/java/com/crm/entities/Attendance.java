package com.crm.entities;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "attendance")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attendance {

    @Id
    @GeneratedValue(generator = "UUID")
    @Column(name = "attendance_id", updatable = false, nullable = false)
    private UUID attendanceId;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @ManyToOne
    @JoinColumn(name = "event_instance_id", nullable = false)
    private EventInstance eventInstance;

    @Column(name = "status", nullable = false, length = 10)
    private String status;

    @Column(name = "marked_at")
    private Timestamp markedAt;

    @Column(name = "active_flag", nullable = false)
    private String activeFlag;
}
