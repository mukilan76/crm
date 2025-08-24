package com.crm.services;

import com.crm.entities.Group;
import com.crm.entities.Member;
import com.crm.models.MemberVo;
import com.crm.models.ResponseVo;
import com.crm.repositories.GroupRepository;
import com.crm.repositories.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    private final GroupRepository groupRepository;

    public ResponseVo saveMember(MemberVo memberVo) {
        String message = "";
        if (memberVo.getMemberId() == null) {
            Member member = buildMember(memberVo);
            if (member != null) {
                memberRepository.save(member);
                message = "saved member successfully";
            }
        } else {
            Optional<Member> optionalMember = memberRepository.findById(memberVo.getMemberId());
            if (optionalMember.isPresent()) {
                Member member = optionalMember.get();
                member.setDob(memberVo.getDob());
                member.setFirstName(memberVo.getFirstName());
                member.setLastName(memberVo.getLastName());
                member.setGender(memberVo.getGender());
                member.setDob(memberVo.getDob());
                member.setPhoneNumber(memberVo.getPhoneNumber());
                member.setEmail(memberVo.getEmail());
                member.setGroup(getGroup(memberVo));
                member.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
                message = "updated member successfully";
            }
            message = "member not found";
        }
        return ResponseVo.builder().message(message).build();
    }

    public Member buildMember(MemberVo vo) {
        Timestamp  timeStamp=  new Timestamp(System.currentTimeMillis());
        if (vo != null) {
            return Member.builder()
                    .firstName(vo.getFirstName())
                    .lastName(vo.getLastName())
                    .group(getGroup(vo))
                    .gender(vo.getGender())
                    .dob(vo.getDob())
                    .phoneNumber(vo.getPhoneNumber())
                    .email(vo.getEmail())
                    .createdAt(timeStamp)
                    .updatedAt(timeStamp)
                    .build();
        }
        return null;
    }

    public Group getGroup(MemberVo vo) {
        if (vo != null && vo.getGroupId() != null) {
            return groupRepository.findById(vo.getGroupId()).orElse(null);
        }
        return null;
    }
}
