package com.crm.models;

import com.crm.entities.Group;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberVo {
    private UUID memberId;
    private String firstName;
    private String lastName;
    private UUID groupId;
    private String groupName;
    private String gender;
    private LocalDate dob;
    private String phoneNumber;
    private String email;
    private boolean present;
    private Timestamp markedAt;
}
