package com.crm.models;

import com.crm.entities.Member;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GroupVo {
    private UUID groupId;
    private String groupName;
    private String address;
    private String phoneNumber;
    private String email;
    private List<Member> members;
}
