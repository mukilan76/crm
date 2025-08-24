package com.crm.services;

import com.crm.entities.Group;
import com.crm.models.GroupVo;
import com.crm.models.ResponseVo;
import com.crm.repositories.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;

    public ResponseVo saveGroup(GroupVo groupVo) {
        String message = "";
        if (groupVo.getGroupId() == null) {
            Group group = buildGroup(groupVo);
            if (group != null) {
                groupRepository.save(group);
                message = "Saved group successfully";
            }
        } else {
            Optional<Group> optionalGroup = groupRepository.findById(groupVo.getGroupId());
            if (optionalGroup.isPresent()) {
                Group group = optionalGroup.get();
                group.setGroupName(groupVo.getGroupName());
                group.setAddress(groupVo.getAddress());
                group.setPhoneNumber(groupVo.getPhoneNumber());
                group.setEmail(groupVo.getEmail());
                group.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
//                if (groupVo.getMembers() != null) {
//                    group.setMembers(groupVo.getMembers());
//                }

                groupRepository.save(group);
                message = "Updated group successfully";
            } else {
                message = "Group not found";
            }
        }

        return ResponseVo.builder().message(message).build();
    }

    private Group buildGroup(GroupVo vo) {
        if (vo != null) {
            Timestamp timeStamp =new Timestamp(System.currentTimeMillis());
            return Group.builder().groupName(vo.getGroupName()).address(vo.getAddress()).phoneNumber(vo.getPhoneNumber()).email(vo.getEmail()).members(vo.getMembers())
                    .createdAt(timeStamp).updatedAt(timeStamp).build();
        }
        return null;
    }
}

