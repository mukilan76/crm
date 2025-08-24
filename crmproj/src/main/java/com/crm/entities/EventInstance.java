package com.crm.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "events")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventInstance {
    @Id
    @GeneratedValue(generator = "UUID")
    @Column(name = "event_instance_id", updatable = false, nullable = false)
    private UUID eventInstanceId;

    @Column(name = "event_instance_name")
    private String eventInstanceName;

    @Column(name = "start_time")
    private Timestamp startTime;

    @Column(name = "end_time" )
    private Timestamp endTime;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Timestamp createdAt;

    @Column(name = "updated_at")
    private Timestamp updatedAt;

    @Column(name = "active_flag", nullable = false)
    private String activeFlag;

}
