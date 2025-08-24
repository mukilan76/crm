package com.crm.services;

import com.crm.entities.Attendance;
import com.crm.entities.Event;
import com.crm.entities.Member;
import com.crm.models.*;
import com.crm.repositories.AttendanceRepository;
import com.crm.repositories.EventRepository;
import com.crm.repositories.MemberRepository;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    private final EventRepository eventRepository;

    private final MemberRepository memberRepository;

    private final QueryBuildingService queryBuildingService;

    private final CommonService commonService;

    public ResponseVo saveAttendance(AttendanceVo vo) {
        List<MemberAttendanceVo> attendanceList = vo.getAttendanceList();
        HashMap<UUID, Attendance> attendances = new HashMap<>();
        Event event = eventRepository.findById(vo.getEventId()).orElse(null);
        Set<UUID> memberIdList = new HashSet<>();
        for (MemberAttendanceVo e : attendanceList) {
            buildAttendance(e, attendances, event);
            memberIdList.add(e.getMemberId());
        }
        List<Member> memberList = memberRepository.findByMemberIdList(memberIdList);
        memberList.stream().forEach(member -> {
            Attendance attendance = attendances.get(member.getMemberId());
            attendance.setMember(member);
        });
        attendanceRepository.saveAll(attendances.values());
        return ResponseVo.builder().message("attendance added successfully").build();
    }

    private void buildAttendance(MemberAttendanceVo vo, HashMap<UUID, Attendance> attendances, Event event) {
        String status = BooleanUtils.isTrue(vo.isPresent()) ? "Y" : "N";
        attendances.put(vo.getMemberId(), Attendance.builder().event(event).status(status).activeFlag("Y")
                .markedAt(new Timestamp(System.currentTimeMillis())).build());
    }

    public void getAttendanceList(PageRequestVo vo) {
        StringBuilder finalQueryBuilder = new StringBuilder();
        StringBuilder selectClause = new StringBuilder();
        StringBuilder fromClause = new StringBuilder();
        StringBuilder joinClause = new StringBuilder();
        StringBuilder whereClause = new StringBuilder();
        Map<String, Object> argumentsList = new HashMap<>();
        queryBuildingService.buildWhereClauseBuilder(whereClause, vo, argumentsList);
        queryBuildingService.buildAttendanceFilter(vo, whereClause, argumentsList);
        queryBuildingService.buildJoinClause(joinClause);
        queryBuildingService.buildSelectClauseBuilder(selectClause, vo);
        queryBuildingService.buildFromClauseBuilder(fromClause);
        finalQueryBuilder.append(selectClause).append(fromClause).append(joinClause).append(whereClause);
        Query query = queryBuildingService.getNativeQuery(finalQueryBuilder.toString(), argumentsList);
        List<?> resultList = query.getResultList();
        for (Object row : resultList) {
            buildMemberVo((Object[]) row);
        }
    }
    private MemberVo buildMemberVo(Object[] row) {
        return MemberVo.builder()
                .memberId(commonService.constructUUIDObject(row[0]))
                .groupId(commonService.constructUUIDObject(row[1]))
                .firstName(commonService.constructStringObject(row[2], null))
                .lastName(commonService.constructStringObject(row[3], null))
                .groupName(commonService.constructStringObject(row[4], null))
                .phoneNumber(commonService.constructStringObject(row[5], null))
                .present(getPresent(commonService.constructStringObject(row[6], null)))
                .markedAt(commonService.constructTimestampObject(row[7])).build();
    }

    private boolean getPresent(String status) {
        if (StringUtils.isNotBlank(status)) {
            return StringUtils.equalsIgnoreCase(status, "Y");
        }
        return false;
    }


}
